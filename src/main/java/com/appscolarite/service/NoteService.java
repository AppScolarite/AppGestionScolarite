package com.appscolarite.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;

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

    public static String formater(Double note) {
        return note == null ? "" : String.format(Locale.ROOT, "%.2f", note);
    }

    private static double arrondir(double valeur) {
        return BigDecimal.valueOf(valeur).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}
