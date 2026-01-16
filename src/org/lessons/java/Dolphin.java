package org.lessons.java;

public class Dolphin extends AbstractAnimal implements INuotante{
    @Override 
    public void mangia(){
        System.out.println("Il Delfino mangia delle sardine");
    }

    @Override
    public void verso(){
        System.out.println("Fiiiii");
    }

    @Override 
    public void nuota(){
        System.out.println("Sto nuotando!!!!");
    }

}
