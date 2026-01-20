package org.lessons.java;

public class Dog extends AbstractAnimal {

    public Dog(String nomeComune, double pesoInKg) {
        super(nomeComune, "Canis lupus familiaris", pesoInKg);
    }

    @Override
    public void verso() {
        System.out.println("Bau Bau");
    }

    @Override
    public void mangia() {
        System.out.println("Il cane mangia delle crocchette e della carne!");
    }

}
