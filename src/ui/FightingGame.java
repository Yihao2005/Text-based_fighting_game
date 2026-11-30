package ui;

import domain.Character;
import domain.EnemyCharacter;
import domain.HeroCharacter;
import item.Consumable;
import util.ConsoleInput;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class FightingGame {

    public void gameStart(String username){
        System.out.println("====================================");
        System.out.println("==" + username +"== Welcome to the TFG  =⚔️⚔️===");
        System.out.println("====================================");

        HeroCharacter player = createHero(username);
        System.out.println("Hero created successfully!");
        System.out.println("\uD83D\uDCA5 Starting Stats: " + player.show());
        System.out.println("\uD83D\uDCA5 Skills: " + player.showSkill());

        ArrayList<EnemyCharacter> enemyList = new ArrayList<>();
        enemyList.add(new EnemyCharacter("Novice Warrior", 80, 15, 10, "Heavy Strike"));
        enemyList.add(new EnemyCharacter("Agile Assassin", 60, 20, 5, "Quick Attack"));
        enemyList.add(new EnemyCharacter("Armored Tank", 120, 10, 20, "Defensive Stance"));
        enemyList.add(new EnemyCharacter("Mysterious Mage", 70, 25, 8, "Fireball"));

        ArrayList<Consumable>  consumableList = new ArrayList<>();
        consumableList.add(new Consumable("Peach", 10));
        consumableList.add(new Consumable("Fried Egg", 20));
        consumableList.add(new Consumable("Wine-Braised Chicken", 30));
        consumableList.add(new Consumable("Black-Backed Bass", 40));
        consumableList.add(new Consumable("Jade Soup", 50));


        int count = 1;
        int wins = 0;

        while(player.isAlive()){
            if (count > 1){
                for (int i = 0; i < enemyList.size(); i++) {
                    EnemyCharacter e = enemyList.get(i);
                    e.maxHP += 10;
                    e.HP = e.maxHP;
                    e.attack += 3;
                    e.defense += 2;
                    e.defending = false;
                }
            }

            Random r =  new Random();
            int index = r.nextInt(enemyList.size());
            EnemyCharacter e = enemyList.get(index);
            System.out.println(e.show());

            System.out.println("================================================");
            System.out.println("⚔\uFE0F " + count + "th Battle! Enemy: " + e.name);

            int round = 1;

            while (player.isAlive()){
                System.out.println("================================================");
                System.out.println("⚔\uFE0F " + "Round " + round);
                System.out.println(getHealthBar(player));
                System.out.println(getMagicBar(player));
                System.out.println(getHealthBar(e));
                playerTurn(player, e);
                if (!e.isAlive()){
                    System.out.println("\uD83C\uDF89 You beat " + e.name + "!");
                    player.restoreMP(30);
                    wins++;
                    break;
                }

                enemyTurn(e, player);
                if (!player.isAlive()){
                    System.out.println("\uD83D\uDC80 You are beaten by " + e.name + "!");
                    break;
                }

                round++;
            }

            if (player.isAlive()){
                int healHp = 20 + r.nextInt(21);
                player.heal(healHp);
                System.out.println("❤\uFE0F You win this Battle! Heal: " + healHp);

                if (r.nextInt(10) < 3){
                    Consumable itemAdded = consumableList.get(r.nextInt(consumableList.size()));
                    player.inventory.add(itemAdded);
                    System.out.println(itemAdded + " is added to inventory!");
                }

                System.out.println("\uD83C\uDFC6 current wins: " + wins);
                System.out.println("===============================================");
            }

            if (player.isAlive() && wins > 0 && (wins % 3) == 0){
                System.out.println("Congratulations! You could strengthen your attribute!");
                player.maxHP += 30;
                player.attack += 5;
                player.defense += 3;
                System.out.println("MaxHP + 30, Attack + 5, Defense + 3");
                System.out.println("Current attribute: " + player.show());
            }

            if (player.isAlive()){
                System.out.println("Start next Battle? (y/n)");
                String input = ConsoleInput.readLine();
                if ("y".equalsIgnoreCase(input)){
                    count++;
                    continue;
                }else{
                    break;
                }
            }
        }

        System.out.println("=========================");
        System.out.println("Game Ends!");
        System.out.println("Total wins: " + wins);
        System.out.println("Thanks for playing!");
        System.exit(0);
    }

    public HeroCharacter createHero(String username){
        System.out.println("Creating your hero...");
        System.out.println("Hero name: " + username);
        System.out.println("Please assign your attribute (20 totally)");
        System.out.println("1. Heart (+10HP / each)");
        System.out.println("2. Attack (+2ATK / each)");
        System.out.println("3. Defence (+1DEF / each)");

        int points = 20;
        Scanner sc = ConsoleInput.scanner();
        String[] attributes = {"Heart", "Attack", "Defence"};
        int[] values = new int[3];

        for (int i = 0; i < attributes.length; i++) {
            System.out.println("Assigning to " + attributes[i] + "(" + points +" left): ");
            int input = ConsoleInput.readInt(sc);
            if (input < 0) {
                input = 0;
                System.out.println("Invalid input! Assigning to " + attributes[i] +" 0 points by default!");
            }
            if (input > points) {
                System.out.println("Attribute points is not enough! Assigning all to " + attributes[i] +"!");
                input = points;
            }
            values[i] = input;
            points -= input;
        }

        HeroCharacter player =  new HeroCharacter(username, 100 + values[0] * 10,
                                         10 + values[1] * 2,
                                            values[2] * 1);

        player.skillList.add("Basic Attack");
        player.skillList.add("Power Strike");
        player.skillList.add("Life Drain");

        return player;

    }

    public String getHealthBar(Character c){
        int barLength = 20;
        int filled = (int) (c.HP * 1.0 / c.maxHP * barLength);
        StringBuilder sb = new StringBuilder();
        sb.append(c.name).append(": [");
        for (int i = 0; i < barLength; i++) {
            if (i < filled) {
                sb.append("█");
            }else{
                sb.append(" ");
            }
        }
        sb.append("]").append(c.HP).append("/").append(c.maxHP).append("/").append(" HP");
        return sb.toString();
    }

    public String getMagicBar(HeroCharacter c){
        int barLength = 20;
        int filled = (int) (c.MP * 1.0 / c.maxMP * barLength);
        StringBuilder sb = new StringBuilder();
        sb.append(c.name).append(": [");
        for (int i = 0; i < barLength; i++) {
            if (i < filled) {
                sb.append("█");
            }else{
                sb.append(" ");
            }
        }
        sb.append("]").append(c.MP).append("/").append(c.maxMP).append("/").append(" MP");
        return sb.toString();
    }

    public void playerTurn(HeroCharacter player, EnemyCharacter e){
        System.out.println("===== Your Turn =====");
        for (int i = 0; i < player.skillList.size(); i++) {
            System.out.println((i + 1) + ": " + player.skillList.get(i));
        }
        System.out.println((player.skillList.size() + 1) + ": Use items");
        System.out.println("Select (1 - 4):");
        Scanner sc = ConsoleInput.scanner();
        String input = sc.nextLine().trim();
        switch (input) {
            default:
                System.out.println("Invalid input! Basic Attack by default");
            case "1":
                System.out.println("1. Basic Attack");
                int damage1 = calculateDamage(player.attack, e.defense);
                System.out.println("⚔\uFE0F You use Basic Attack to " + e.name + "! Cause " + damage1 + "points damage!");
                e.takeDamage(damage1);
                break;

            case "2":
                if (player.MP < 10){
                    System.out.println("You do not have enough MP! Power Strike failed!");
                    break;
                }

                if (player.HP > 10) {
                    System.out.println("2. Power Strike");
                    player.takeDamage(10);
                    int damage2 = calculateDamage((int) ( player.attack * 1.8), e.defense);
                    System.out.println("\uD83D\uDCA5 Cost 10HP and 10MP, you use Power Strike to " + e.name + "! Cause " +  damage2 + "points damage!");
                    e.takeDamage(damage2);
                    player.MP -= 10;
                }else{
                    System.out.println("You don't have enough HP! Strike failed!");
                }
                break;

            case "3":
                if (player.MP < 10){
                    System.out.println("You do not have enough MP! Life Drain failed!");
                    break;
                }

                if (player.HP > 10) {
                    System.out.println("3. Life Drain");
                    player.takeDamage(10);
                    Random r = new Random();
                    int healHP = r.nextInt(21);
                    player.heal(healHP);
                    System.out.println("\uD83D\uDC96 Cost 10HP and 10MP, you use life drain to heal " + healHP + " HP!");
                    player.MP -= 10;
                }else {
                    System.out.println("You don't have enough HP! Life drain failed!");
                }
                break;

            case "4":
                player.useConsumable(sc);
        }
    }

    public int calculateDamage(int attack, int defense){
        return Math.max(attack - defense, 1);
    }

    public void enemyTurn(EnemyCharacter e, HeroCharacter player){
        System.out.println("===== " + e.name + "'s Turn =====");
        Random r = new Random();
        String action = "Basic Attack";
        if (r.nextBoolean()){
            action = e.skill;
        }

        switch (action) {
            case "Basic Attack":
                System.out.println(e.name + " uses Basic Attack!");
                int damage1 = calculateDamage(e.attack, player.defense);
                System.out.println( );
                System.out.println("⚔\uFE0F" + e.name +" uses Basic Attack to you! Cause " + damage1 + "points damage!");
                player.takeDamage(damage1);
                break;
            case "Defensive Stance":
                System.out.println(e.name + " uses Defensive Stance!");
                e.defending = true;
                System.out.println("\uD83D\uDEE1\uFE0F " + e.name + " uses Defensive Stance!");
                break;
            case "Heavy Strike":
                System.out.println(e.name + " uses Heavy Strike!");
                int damage2 = calculateDamage((int)(e.attack * 1.5),  player.defense);
                System.out.println("\uD83D\uDCA5 " + e.name + " uses Heavy Strike to you! Cause " +  damage2 + "points damage!");
                player.takeDamage(damage2);
                break;
            case "Quick Attack":
                System.out.println(e.name + " uses Quick Attack!");
                int damage3 = 0;
                for (int i = 0; i < 2; i++){
                    int temp = calculateDamage(e.attack / 2, player.defense);
                    damage3 += temp;
                }
                System.out.println("🗡️ " + e.name + " uses Quick Attack to you! Cause " + damage3 + "points damage!");
                player.takeDamage(damage3);
                break;
            case "Fireball":
                System.out.println(e.name + " uses Fireball!");
                int damage4 = calculateDamage((int)(e.attack * 1.8), player.defense);
                System.out.println("⚡\uD83D\uDCA5 " + e.name + " uses Fireball to you! Cause " + damage4 + "points damage!");
                player.takeDamage(damage4);
                break;
        }

    }
}
