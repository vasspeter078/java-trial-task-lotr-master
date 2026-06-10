package main.entity;

public class Encounter {

    Enemy enemy;
    int number;

    public Encounter(Enemy enemy, int number) {
        this.enemy = enemy;
        this.number = number;
    }

    public Enemy getEnemy() {
        return enemy;
    }

    public void setEnemy(Enemy enemy) {
        this.enemy = enemy;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }
}
