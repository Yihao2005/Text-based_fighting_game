package item;

import domain.Character;

public class Consumable {
    private String name;
    private int healAmount;

    public Consumable(String name, int healAmount) {
        this.name = name;
        this.healAmount = healAmount;
    }

    @Override
    public String toString() {
        return name;
    }

    public int getHealAmount() {
        return healAmount;
    }

    public void use(Character c) {
        c.heal(healAmount);
    }
}
