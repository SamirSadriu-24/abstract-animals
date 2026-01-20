package org.lessons.java;

public class Main {

    public static void faiVolare(IVolante animale) {
        animale.vola();
    }

    public static void faiNuotare(INuotante animale) {
        animale.nuota();
    }

    public static void main(String[] args) throws Exception {
        System.out.println("________________________________");

        AbstractAnimal passerotto = new Sparrow("Passerotto", 0.34);
        System.out.println("Nome scientifico: " + ((Sparrow) passerotto).getScientificName());
        System.out.println("Nome comune: " + passerotto.getNomeComune());
        passerotto.dorme();
        passerotto.mangia();
        passerotto.verso();
        faiVolare((IVolante) passerotto);

        System.out.println("________________________________");

        AbstractAnimal delfino = new Dolphin("Delfino", 100);
        System.out.println("Nome scientifico: " + ((Dolphin) delfino).getScientificName());
        System.out.println("Nome comune: " + delfino.getNomeComune());
        delfino.verso();
        delfino.mangia();
        faiNuotare((INuotante) delfino);

        System.out.println("________________________________");

    }

}
