package com.appscolarite.model;

import java.util.ArrayList;
import java.util.List;

/** Notes d'un étudiant dans la matière d'un professeur, dans l'ordre des contrôles. */
public class NotesEtudiant {

    private final String codeMassar;
    private final String nomComplet;
    private final List<Double> notes = new ArrayList<>();

    public NotesEtudiant(String codeMassar, String nomComplet) {
        this.codeMassar = codeMassar;
        this.nomComplet = nomComplet;
    }

    public String getCodeMassar() {
        return codeMassar;
    }

    public String getNomComplet() {
        return nomComplet;
    }

    public List<Double> getNotes() {
        return notes;
    }
}
