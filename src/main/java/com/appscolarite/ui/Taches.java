package com.appscolarite.ui;

import javafx.concurrent.Task;
import javafx.scene.Node;

import java.util.concurrent.Callable;
import java.util.function.Consumer;

/** Accès à la base hors du thread JavaFX : l'écran ne gèle pas pendant une requête. */
public final class Taches {

    private static Node indicateur;
    private static int enCours;
    private static boolean erreurAffichee;

    private Taches() {
    }

    /** Indicateur de l'écran principal, visible tant qu'un chargement est en cours. */
    public static void setIndicateur(Node node) {
        indicateur = node;
        enCours = 0;
        indicateur.setVisible(false);
    }

    /** Exécute travail en arrière-plan puis suite sur le thread JavaFX ; une erreur est affichée. */
    public static <T> void lancer(Callable<T> travail, Consumer<T> suite) {
        lancer(null, travail, suite);
    }

    /** Pareil, avec bloque désactivé pendant la requête (pas de double clic). */
    public static <T> void lancer(Node bloque, Callable<T> travail, Consumer<T> suite) {
        Task<T> tache = new Task<>() {
            @Override
            protected T call() throws Exception {
                return travail.call();
            }
        };
        tache.setOnSucceeded(e -> {
            terminer(bloque);
            suite.accept(tache.getValue());
        });
        tache.setOnFailed(e -> {
            terminer(bloque);
            // Base arrêtée : toutes les requêtes de l'écran échouent ensemble, un seul message suffit.
            if (!erreurAffichee) {
                erreurAffichee = true;
                Dialogs.erreur(tache.getException());
                erreurAffichee = false;
            }
        });
        enCours++;
        afficherIndicateur();
        if (bloque != null) {
            bloque.setDisable(true);
        }
        Thread thread = new Thread(tache);
        thread.setDaemon(true);
        thread.start();
    }

    private static void terminer(Node bloque) {
        enCours--;
        afficherIndicateur();
        if (bloque != null) {
            bloque.setDisable(false);
        }
    }

    private static void afficherIndicateur() {
        if (indicateur != null) {
            indicateur.setVisible(enCours > 0);
        }
    }
}
