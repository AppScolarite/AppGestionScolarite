package com.appscolarite.ui;

import java.time.LocalDate;

final class Saisie {

    private Saisie() {
    }

    /** Message d'erreur pour les champs communs aux profils, ou null si tout est valide. */
    static String verifierCompte(LocalDate naissance, String username, String motDePasse) {
        if (naissance == null || username.isBlank() || motDePasse.isBlank()) {
            return "La date de naissance, le nom d'utilisateur et le mot de passe sont obligatoires.";
        }
        if (username.length() > 20 || motDePasse.length() > 20) {
            return "Le nom d'utilisateur et le mot de passe font au plus 20 caractères.";
        }
        return null;
    }
}
