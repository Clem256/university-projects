package com.mycompany.qualitedev.type;

import com.mycompany.qualitedev.FenetreEntree;

public class Battle {
    private FenetreEntree pokemon1;
    private FenetreEntree pokemon2;

    public Battle(FenetreEntree pokemon1, FenetreEntree pokemon2) {
        this.pokemon1 = pokemon1;
        this.pokemon2 = pokemon2;
    }

    public void fight() {
        FenetreEntree first = (pokemon1.getSpeed1() > pokemon2.getSpeed2()) ? pokemon1 : pokemon2;
        FenetreEntree second = (first == pokemon1) ? pokemon2 : pokemon1;

        int damage1 = calculateDamage(first, second);
        int damage2 = calculateDamage(second, first);
        second.setPv2(second.getPv2() - damage1);
        first.setPv1(first.getPv1() - damage2);

        if (first.getPv1() <= 0) {
            System.out.println(first.getName() + " est KO. " + second.getName() + " gagne!");
        } else if (second.getPv2() <= 0) {
            System.out.println(second.getName() + " est KO. " + first.getName() + " gagne !");
        }
    }

    private int calculateDamage(FenetreEntree attacker, FenetreEntree defender) {
        return attacker.getAtt1() - defender.getDef2();
    }
}