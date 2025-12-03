package com.edu.test.domain;

public class Mage extends Unit {

    private int mp;

    public Mage(String name, int hp, int mp) {
        super(name, hp);
        this.mp = mp;
    }

    public int getMp() {
        return mp;
    }

    @Override
    public int getDamage(int dmg) {
        hp -= dmg;
        return dmg;
    }

    @Override
    public void getHeal(int heal) {
        hp += heal;
    }

    @Override
    public void attack(Unit unit) {
        int dmg = 30;
        if (mp > 0) {
            unit.getDamage(dmg * 2);
            mp -= 5;
        } else {
            unit.getDamage(dmg);
        }
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Mp: " + mp);
    }
}
