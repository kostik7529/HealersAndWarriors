package com.edu.test.domain;

import com.edu.test.service.Printable;

public abstract class Unit implements Printable {
    private String name;
    protected int hp;

    public Unit(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public abstract int getDamage(int dmg);

    public abstract void attack(Unit unit);

    public abstract void getHeal(int heal);

    @Override
    public void printInfo() {
        System.out.println();
        System.out.println("===============");
        System.out.println("Name: " + name);
        System.out.println("Hp: " + hp);
    }
}
