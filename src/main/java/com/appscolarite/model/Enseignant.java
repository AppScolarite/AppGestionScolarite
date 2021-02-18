package com.appscolarite.model;

/** Un professeur et la matière qu'il enseigne. */
public class Enseignant {

    private final String codeProfesseur;
    private final String nomProfesseur;
    private final int matiereId;
    private final String matiere;

    public Enseignant(String codeProfesseur, String nomProfesseur, int matiereId, String matiere) {
        this.codeProfesseur = codeProfesseur;
        this.nomProfesseur = nomProfesseur;
        this.matiereId = matiereId;
        this.matiere = matiere;
    }

    public String getCodeProfesseur() {
        return codeProfesseur;
    }

    public String getNomProfesseur() {
        return nomProfesseur;
    }

    public int getMatiereId() {
        return matiereId;
    }

    public String getMatiere() {
        return matiere;
    }

    @Override
    public String toString() {
        return matiere + " - " + nomProfesseur;
    }
}
