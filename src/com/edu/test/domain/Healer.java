package com.edu.test.domain;

public class Healer extends Unit {
    private int tick = 0;
    private final int heal;

    public Healer(String name, int hp, int heal) {
        super(name, hp);
        this.heal = heal;
    }

    public int getHeal() {
        return heal;
    }

    public void heal(Unit unit) {
        if (tick % 3 == 0) {
            unit.getHeal(heal);
        }
        else {
            tick++;
        }
    }

    @Override
    public void getHeal(int heal) {
        hp += heal;
    }

    @Override
    public int getDamage(int dmg) {
        hp -= dmg;
        return dmg;
    }

    @Override
    public void attack(Unit unit) {
        unit.getDamage(15);
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Heal: " + heal + ", tick: " + tick % 3);
    }
}
