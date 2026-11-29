package domain;

public class EnemyCharacter extends Character {
    public String skill;
    public boolean defending;

    public EnemyCharacter(){
        super();
    }

    public EnemyCharacter(String name, int HP, int attack, int defense, String skill) {
        super(name, HP, attack, defense);
        this.skill = skill;
    }

    @Override
    public void takeDamage(int amount) {
        if (defending) {
            amount = amount / 2 > 1 ? amount / 2 : 1;
            defending = false;
        }
        super.takeDamage(amount);

    }
}
