package com.appscolarite.ui;

import com.appscolarite.service.MotDePasseService;
import javafx.scene.control.DatePicker;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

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

    /** Date du champ, y compris tapée sans appuyer sur Entrée (ignorée sinon par JavaFX 11) ; null si vide ou invalide. */
    static LocalDate date(DatePicker champ) {
        try {
            champ.setValue(champ.getConverter().fromString(champ.getEditor().getText()));
        } catch (DateTimeParseException e) {
            champ.setValue(null);
        }
        return champ.getValue();
    }

    /** Heure saisie « 9:30 », « 9h30 » ou « 15h », ou null si elle est invalide. */
    static LocalTime heure(String saisie) {
        String texte = saisie.trim().toLowerCase().replace('h', ':');
        if (texte.endsWith(":")) {
            texte += "00";
        }
        try {
            return LocalTime.parse(texte, DateTimeFormatter.ofPattern("H:mm"));
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    /** Hachage du nouveau mot de passe, ou null pour garder l'actuel. */
    static String nouveauMotDePasse(String saisie) {
        return saisie.isEmpty() ? null : MotDePasseService.hacher(saisie);
    }
}
