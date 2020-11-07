package com.appscolarite.model;

public class Groupe {

    private final int id;
    private final String libelle;

    public Groupe(int id, String libelle) {
        this.id = id;
        this.libelle = libelle;
    }

    public int getId() {
        return id;
    }

    public String getLibelle() {
        return libelle;
    }

    @Override
    public String toString() {
        return libelle;
    }
}
