package com.example;

public class Televisore extends Elettrodomestico{
    private int dim;
    private String schermo;

    public Televisore(String marca, String modello, double prezzo, int garanzia, int dim, String schermo) {
        super(marca, modello, prezzo, garanzia);
        this.dim = dim;
        this.schermo = schermo;
    }
    public Televisore (Televisore t){
        super(t.getMarca(), t.getModello(), t.getPrezzo(), t.getGaranzia());
        this.dim = t.dim;
        this.schermo = t.schermo;
    }
    public int getDim() {
        return dim;
    }

    public void setDim(int dim) {
        this.dim = dim;
    }

    public String getSchermo() {
        return schermo;
    }

    public void setSchermo(String schermo) {
        this.schermo = schermo;
    }

    @Override
    public String toString() {
        return super.toString()+ "Televisore [dim=" + dim + ", schermo=" + schermo + "]";
    }
       
    
}
