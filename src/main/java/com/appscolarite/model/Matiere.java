package com.appscolarite.model;

public class Matiere {

    private final int id;
    private final String libelle;
    private final int coefficient;

    public Matiere(int id, String libelle, int coefficient) {
        this.id = id;
        this.libelle = libelle;
        this.coefficient = coefficient;
    }

    public int getId() {
        return id;
    }

    public String getLibelle() {
        return libelle;
    }

    public int getCoefficient() {
        return coefficient;
    }

    @Override
    public String toString() {
        return libelle;
    }
}
