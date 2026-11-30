package domain;

import java.util.ArrayList;

public class HeroCharacter extends Character {
    public ArrayList<String> skillList;
    public int maxMP;
    public int MP;

    public HeroCharacter() {
        super();
        skillList = new ArrayList<>();
        maxMP = 100;
        MP = maxMP;
    }

    public HeroCharacter(String name, int HP, int attack, int defense) {
        super(name, HP, attack, defense);
        skillList = new ArrayList<>();
        maxMP = 100;
        MP = maxMP;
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

}
