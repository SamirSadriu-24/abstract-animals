package org.lessons.java;

public class Dolphin extends AbstractAnimal implements INuotante {

    public Dolphin(String nomeComune, double pesoInKg) {
        super(nomeComune, "Delphinidae", pesoInKg);
    }

    @Override
    public void mangia() {
        System.out.println("Il Delfino mangia delle sardine");
    }

    @Override
    public void verso() {
        System.out.println("Fiiiii");
    }

    @Override
    public void nuota() {
        System.out.println("Sto nuotando!!!!");
    }

}
