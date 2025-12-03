package com.edu.test;

import com.edu.test.domain.*;
import com.edu.test.service.Printable;

public class App {
    public static void main(String[] args) {
        Unit warrior1 = new Warrior("Lexa", 100, 10);
        Unit mage1 = new Mage("Vladimir", 70, 50);
        Healer healer1 = new Healer("Silvia", 40, 15);
        Healer healer2 = new Healer("Anna", 50, 10);
//        User user = new User("anepretimov", "anepretimov@ya.ru");

        Printable[] printables = {warrior1, mage1, healer1, healer2};
        for (Printable printable : printables) {
            printable.printInfo();
        }


        System.out.println("\n\n=========DEMO==========");
        while (mage1.getHp() > 0 && warrior1.getHp() > 0) {
            mage1.attack(warrior1);
            warrior1.attack(mage1);
            healer1.heal(warrior1);
            healer2.heal(mage1);

            mage1.printInfo();
            warrior1.printInfo();
        }
        System.out.println("\n\n=========RES==========");
        mage1.printInfo();
        warrior1.printInfo();
    }
}
