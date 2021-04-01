package com.appscolarite.ui;

import com.appscolarite.service.MotDePasseService;

import java.time.LocalDate;

final class Saisie {

    private Saisie() {
    }

    /** Message d'erreur pour les champs communs aux comptes, ou null ; un mot de passe vide laisse l'actuel. */
    static String verifierCompte(LocalDate naissance, String username, String motDePasse) {
        if (naissance == null || username.isBlank()) {
            return "La date de naissance et le nom d'utilisateur sont obligatoires.";
        }
        if (username.length() > 20) {
            return "Le nom d'utilisateur fait au plus 20 caractères.";
        }
        if (!motDePasse.isEmpty() && (motDePasse.length() < 6 || motDePasse.length() > 50)) {
            return "Le mot de passe fait entre 6 et 50 caractères.";
        }
        return null;
    }

    /** Hachage du nouveau mot de passe, ou null pour garder l'actuel. */
    static String nouveauMotDePasse(String saisie) {
        return saisie.isEmpty() ? null : MotDePasseService.hacher(saisie);
    }
}
