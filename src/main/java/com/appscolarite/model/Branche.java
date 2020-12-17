package com.appscolarite.model;

public class Branche {

    private final int id;
    private final String libelle;
    private final double prerequisNote;
    private final String description;

    public Branche(int id, String libelle, double prerequisNote, String description) {
        this.id = id;
        this.libelle = libelle;
        this.prerequisNote = prerequisNote;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getLibelle() {
        return libelle;
    }

    public double getPrerequisNote() {
        return prerequisNote;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return libelle;
    }
}
