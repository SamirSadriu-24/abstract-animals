package org.lessons.java;

public class Dog extends AbstractAnimal{

    @Override
    public void verso() {
        System.out.println("Bau Bau");
    }

    @Override
    public void mangia() {
        System.out.println("Il cane mangia delle crocchette e della carne!");
    }
    

}
