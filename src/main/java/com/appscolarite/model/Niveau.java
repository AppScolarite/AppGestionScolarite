package com.appscolarite.model;

public class Niveau {

    private final int id;
    private final String libelle;

    public Niveau(int id, String libelle) {
        this.id = id;
        this.libelle = libelle;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return libelle;
    }
}
