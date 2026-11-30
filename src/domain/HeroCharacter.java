package domain;

import item.Consumable;
import util.ConsoleInput;

import java.util.ArrayList;
import java.util.Scanner;

public class HeroCharacter extends Character {
    public ArrayList<String> skillList;
    public int maxMP;
    public int MP;
    public ArrayList<Consumable> inventory;

    public HeroCharacter() {
        super();
        skillList = new ArrayList<>();
        maxMP = 100;
        MP = maxMP;
        inventory = new ArrayList<>();
    }

    public HeroCharacter(String name, int HP, int attack, int defense) {
        super(name, HP, attack, defense);
        skillList = new ArrayList<>();
        maxMP = 100;
        MP = maxMP;
        inventory = new ArrayList<>();
    }

    public String showSkill() {
        StringBuilder skills = new StringBuilder();
        for (int i = 0; i < skillList.size(); i++) {
            skills.append(skillList.get(i));
            if (i != skillList.size() - 1) {
                skills.append(", ");
            }
        }
        return skills.toString();
    }

    public String showInventory() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < inventory.size(); i++) {
            sb.append(i + 1).append(". ").append(inventory.get(i).toString())
                    .append("(+").append(inventory.get(i).getHealAmount()).append("HP)");
            if (i != inventory.size() - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public void restoreMP(int percentage) {
        if (percentage > 100) {
            percentage = 100;
        }

        if (percentage < 0) {
            percentage = 0;
        }

        double rate = percentage / 100.0;

        MP += (int) (rate * maxMP);

        MP = Math.min(MP, maxMP);
    }

    public void useConsumable(Scanner sc) {
        if (inventory.isEmpty()) {
            System.out.println("Your inventory is empty!!!");
            return;
        }
        System.out.println(showInventory());
        int input;
        while (true) {
            System.out.println("Select the item you want to use:");
            input = ConsoleInput.readInt(sc);
            if (input < 1 || input > inventory.size()) {
                System.out.println("Invalid input! Enter a number between 1 and " + inventory.size());
                continue;
            }
            break;
        }

        Consumable item = inventory.get(input - 1);
        item.use(this);
        System.out.println(item + " is used!");
        inventory.remove(input - 1);
    }

}
