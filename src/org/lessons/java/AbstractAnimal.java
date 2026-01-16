package org.lessons.java;

public abstract class AbstractAnimal {

    public void dorme(){
        System.out.println("Zzz...");
    }

    public void beve(){
        System.out.println("Sta bevendo");
    }

    public abstract void verso();
    public abstract void mangia();

}
