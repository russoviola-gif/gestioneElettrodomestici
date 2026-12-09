package com.example;

public class Lavatrice extends Elettrodomestico {
    private double capacitaCarico;
    private int giri;
    private String classeEnergetica;

    public Lavatrice(String marca, String modello, double prezzo, int garanzia, double capacitaCarico, int giri, String classeEnergetica) {
        super(marca, modello, prezzo, garanzia);
        this.capacitaCarico = capacitaCarico;
        this.giri = giri;
        this.classeEnergetica = classeEnergetica;
    }
    public Lavatrice (Lavatrice l){
        super(l.getMarca(), l.getModello(), l.getPrezzo(), l.getGaranzia());
        this.capacitaCarico = l.capacitaCarico;
        this.giri = l.giri;
        this.classeEnergetica = l.classeEnergetica;

    }
    @Override
    public String toString() {
        return super.toString()+"Lavatrice [capacitaCarico=" + capacitaCarico + ", giri=" + giri + ", classeEnergetica="
                + classeEnergetica + "]";
    }

}
