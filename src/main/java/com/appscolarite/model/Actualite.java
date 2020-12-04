package com.appscolarite.model;

public class Actualite {

    private final String sujet;
    private final String description;
    private final String auteur;

    public Actualite(String sujet, String description, String auteur) {
        this.sujet = sujet;
        this.description = description;
        this.auteur = auteur;
    }

    public String getSujet() {
        return sujet;
    }

    public String getDescription() {
        return description;
    }

    public String getAuteur() {
        return auteur;
    }
}
