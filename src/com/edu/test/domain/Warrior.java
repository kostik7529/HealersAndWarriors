package com.edu.test.domain;

public class Warrior extends Unit {

    private int armor;

    public Warrior(String name, int hp, int armor) {
        super(name, hp);
        this.armor = armor;
    }

    public int getArmor() {
        return armor;
    }

    @Override
    public int getDamage(int dmg) {
        int resDmg = dmg;
        if (armor > 0) {
            resDmg /= 2;
            armor--;
        }
        hp -= resDmg;
        return resDmg;
    }

    @Override
    public void attack(Unit unit) {
        unit.getDamage(25);
    }

    @Override
    public void getHeal(int heal) {
        hp += heal;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Armor: " + armor);
    }
}
