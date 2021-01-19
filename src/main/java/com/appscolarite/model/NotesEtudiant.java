package com.appscolarite.model;

/** Notes d'un étudiant aux contrôles 1 à 3 d'une matière (null = contrôle non passé). */
public class NotesEtudiant {

    private final String codeMassar;
    private final String nomComplet;
    private final int matiereId;
    private final Double[] controles = new Double[3];

    public NotesEtudiant(String codeMassar, String nomComplet, int matiereId) {
        this.codeMassar = codeMassar;
        this.nomComplet = nomComplet;
        this.matiereId = matiereId;
    }

    public String getCodeMassar() {
        return codeMassar;
    }

    public String getNomComplet() {
        return nomComplet;
    }

    public int getMatiereId() {
        return matiereId;
    }

    public Double[] getControles() {
        return controles;
    }

    public Double getControle(int numero) {
        return controles[numero - 1];
    }

    public void setControle(int numero, Double note) {
        controles[numero - 1] = note;
    }
}
