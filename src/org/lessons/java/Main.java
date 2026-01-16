package org.lessons.java;

public class Main {
    
    public static void faiVolare(IVolante animale){
        animale.vola();
    }

    public static void faiNuotare(INuotante animale){
        animale.nuota();
    }
    
    public static void main(String[] args) throws Exception {
        System.out.println("________________________________");

        AbstractAnimal passerotto = new Sparrow();
        passerotto.dorme();
        passerotto.mangia();
        passerotto.verso();
        faiVolare((IVolante)passerotto);

        System.out.println("________________________________");

        IVolante passerotto2 = new Sparrow();
        faiVolare(passerotto2);

        System.out.println("________________________________");

        AbstractAnimal delfino = new Dolphin();
        delfino.verso();
        delfino.mangia();
        faiNuotare((INuotante)delfino);

        System.out.println("________________________________");

        INuotante delfino2 = new Dolphin();
        faiNuotare(delfino2);

        System.out.println("________________________________");

        
    }
    
    
}
