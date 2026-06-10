package main;

import main.entity.Encounter;
import main.entity.Enemy;
import main.entity.Hero;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Journey {

    List<Hero> heroes;
    List<Encounter> encounters;

    public Journey(List<Hero> heroes, List<Encounter> encounters) {
        this.heroes = heroes;
        this.encounters = encounters;
    }

    public boolean startJourney() {
        System.out.println("Journey started with group " + heroes);
        heroes = Preparation.setFormation(heroes);

        for (Encounter encounter : encounters) {

            if (!raid(encounter)) {
                System.out.println("Journey failed");
                return false;
            }
        }

        System.out.println("Journey was succeed");
        return true;
    }

    /**
     * @param encounter
     * @return true if the heroes survived the raid
     */
    private boolean raid(Encounter encounter) {
        boolean survived = ambush(encounter.getEnemy());

        if (survived) {
            List<List<Hero>> groups = splitUp();

            for (List<Hero> group : groups) {
                System.out.println(group);

                Encounter enemyGroup = new Encounter(encounter.getEnemy(), encounter.getNumber() / 2);
                survived = fight(group, enemyGroup);

                if (!survived) {
                    break;
                }
            }
        }

        return survived;
    }

    /**
     * @param enemy
     * @return true if the first and last hero's health is bigger than the enemies' strength
     */
    private boolean ambush(Enemy enemy) {
        return duel(heroes.get(0), enemy) && duel(heroes.get(heroes.size() - 1), enemy);
    }

    private boolean duel(Hero hero, Enemy enemy) {
        if (hero.getHealth() > enemy.getStrength()) {
            return true;
        } else {
            System.out.println(hero.getName() + " was killed by a(n) " + enemy.getType());
            return false;
        }
    }

    private List<List<Hero>> splitUp() {
        int random = 0;

        if (heroes.size() % 2 == 1) {
            random = Math.toIntExact(Math.round(Math.random()));
        }

        return new ArrayList<>(Arrays.asList(
                new ArrayList<>(heroes.subList(0, (heroes.size() / 2) + random)),
                new ArrayList<>(heroes.subList((heroes.size() / 2) + random, heroes.size())
                )
        ));
    }

    /**
     * @param group
     * @param encounter
     * @return true if the sum of the heroes' health is bigger than the sum of the enemies' strength
     */
    private boolean fight(List<Hero> group, Encounter encounter) {
        int enemyArmyStrength = encounter.getEnemy().getStrength() * encounter.getNumber();
        int heroArmyHealth = group.stream().mapToInt(Hero::getHealth).sum();

        if (heroArmyHealth > enemyArmyStrength) {
            return true;
        } else {
            System.out.println("Hero group (" + group + ") was slain by " + encounter.getNumber() + " " + encounter.getEnemy().getType() + "s");
            return false;
        }

    }

}
