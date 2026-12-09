package com.example;

public class Elettrodomestico {
    private String marca;
    private String modello;
    private double prezzo; 
    private int garanzia;

    public Elettrodomestico(String marca, String modello, double prezzo, int garanzia) {
        this.marca = marca;
        this.modello = modello;
        this.prezzo = prezzo;
        this.garanzia = garanzia;
    }
    public Elettrodomestico(Elettrodomestico e){
        this.marca=e.marca;
        this.modello=e.modello;
        this.prezzo=e.prezzo;
        this.garanzia=e.garanzia;
    }
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModello() {
        return modello;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }

    public int getGaranzia() {
        return garanzia;
    }

    public void setGaranzia(int garanzia) {
        this.garanzia = garanzia;
    }

    @Override
    public String toString() {
        return "Elettrodomestico [marca=" + marca + ", modello=" + modello + ", prezzo=" + prezzo + ", garanzia="
                + garanzia + "]";
    }
    
    
}
