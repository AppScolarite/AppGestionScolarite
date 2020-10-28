package com.appscolarite;

import com.appscolarite.model.Role;
import com.appscolarite.model.Utilisateur;

public final class Session {

    private static Utilisateur utilisateur;

    private Session() {
    }

    public static void ouvrir(Utilisateur u) {
        utilisateur = u;
    }

    public static void fermer() {
        utilisateur = null;
    }

    public static boolean est(Role role) {
        return utilisateur != null && utilisateur.getRole() == role;
    }

    public static String identifiant() {
        return utilisateur.getIdentifiant();
    }

    public static String nomComplet() {
        return utilisateur.getNomComplet();
    }
}
