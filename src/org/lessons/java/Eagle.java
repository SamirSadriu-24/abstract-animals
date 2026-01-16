package org.lessons.java;

public class Eagle extends AbstractAnimal implements IVolante {
    @Override
    public void mangia() {
        System.out.println("L'aquila mangia conigli e lepri");
    }

    @Override
    public void verso() {
        System.out.println("Kiiiii");
    }

    @Override
    public void vola() {
        System.out.println("Sto volando!!!");
    }
}
