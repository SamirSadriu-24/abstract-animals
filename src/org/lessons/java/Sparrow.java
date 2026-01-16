package org.lessons.java;

public class Sparrow extends AbstractAnimal implements IVolante {
    @Override
    public void mangia(){
        System.out.println("Il passerotto mangia dei chicchi di grano.");
    }

    @Override 
    public void verso(){
        System.out.println("Cip-Cip");
    }

    @Override 
    public void vola(){
        System.out.println("Sto volando!!!");
    }
}
