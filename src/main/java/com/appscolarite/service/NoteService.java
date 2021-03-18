package com.appscolarite.service;

import com.appscolarite.model.Matiere;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.Map;

public final class NoteService {

    private NoteService() {
    }

    /** Moyenne des contrôles passés (les notes manquantes sont ignorées), null s'il n'y en a aucun. */
    public static Double moyenne(Double... notes) {
        double somme = 0;
        int nombre = 0;
        for (Double note : notes) {
            if (note != null) {
                somme += note;
                nombre++;
            }
        }
        return nombre == 0 ? null : arrondir(somme / nombre);
    }

    /** Moyenne des matières pondérée par leur coefficient, null si aucune note. */
    public static Double moyenneGenerale(Map<Matiere, Double[]> notesParMatiere) {
        double somme = 0;
        int coefficients = 0;
        for (Map.Entry<Matiere, Double[]> entree : notesParMatiere.entrySet()) {
            Double moyenne = moyenne(entree.getValue());
            if (moyenne != null) {
                somme += moyenne * entree.getKey().getCoefficient();
                coefficients += entree.getKey().getCoefficient();
            }
        }
        return coefficients == 0 ? null : arrondir(somme / coefficients);
    }

    /** Note saisie (virgule acceptée), null si vide ; refuse tout ce qui n'est pas entre 0 et 20. */
    public static Double lire(String saisie) {
        String texte = saisie == null ? "" : saisie.trim().replace(',', '.');
        if (texte.isEmpty()) {
            return null;
        }
        double note;
        try {
            note = Double.parseDouble(texte);
        } catch (NumberFormatException e) {
            note = Double.NaN;
        }
        if (!(note >= 0 && note <= 20)) {
            throw new IllegalArgumentException("La note doit être un nombre entre 0 et 20.");
        }
        return note;
    }

    public static String formater(Double note) {
        return note == null ? "" : String.format(Locale.ROOT, "%.2f", note);
    }

    /** Arrondi à 2 décimales ; le passage par 6 décimales efface l'erreur des doubles (13.204999… → 13.21). */
    private static double arrondir(double valeur) {
        return BigDecimal.valueOf(valeur).setScale(6, RoundingMode.HALF_UP).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}
