package com.appscolarite.ui;

import javafx.concurrent.Task;
import javafx.scene.Node;

import java.util.concurrent.Callable;
import java.util.function.Consumer;

/** Accès à la base hors du thread JavaFX : l'écran ne gèle pas pendant une requête. */
public final class Taches {

    private static Node indicateur;
    private static int enCours;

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
        Task<T> tache = new Task<>() {
            @Override
            protected T call() throws Exception {
                return travail.call();
            }
        };
        tache.setOnSucceeded(e -> {
            terminer();
            suite.accept(tache.getValue());
        });
        tache.setOnFailed(e -> {
            terminer();
            Dialogs.erreur(tache.getException());
        });
        enCours++;
        afficherIndicateur();
        Thread thread = new Thread(tache);
        thread.setDaemon(true);
        thread.start();
    }

    private static void terminer() {
        enCours--;
        afficherIndicateur();
    }

    private static void afficherIndicateur() {
        if (indicateur != null) {
            indicateur.setVisible(enCours > 0);
        }
    }
}
