package org.lessons.java;

public abstract class AbstractAnimal {

    protected String nomeComune;
    protected double pesoInKg;
    protected final String nomeScientifico;

    public AbstractAnimal(String nomeComune, String nomeScientifico, double pesoInKg) {
        this.nomeComune = nomeComune;
        this.pesoInKg = pesoInKg;
        this.nomeScientifico = nomeScientifico;
    }

    public String getScientificName() {
        return this.nomeScientifico;
    }

    public String getNomeComune() {
        return nomeComune;
    }

    public void setNomeComune(String nomeComune) {
        this.nomeComune = nomeComune;
    }

    public double getPesoInKg() {
        return pesoInKg;
    }

    public void setPesoInKg(double pesoInKg) {
        if (pesoInKg > 0) {
            this.pesoInKg = pesoInKg;
        } else {
            System.out.println("il peso dev'essere maggiore di 0");
        }
    }

    public void dorme() {
        System.out.println("Zzz...");
    }

    public void beve() {
        System.out.println("Sta bevendo");
    }

    public abstract void verso();

    public abstract void mangia();

}
