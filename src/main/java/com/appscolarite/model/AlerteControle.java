package com.appscolarite.model;

import java.time.LocalDate;

public class AlerteControle {

    private final int groupeId;
    private final String groupe;
    private final LocalDate date;
    private final String heureDebut;
    private final String heureFin;
    private final String statut;
    private final String description;

    public AlerteControle(int groupeId, String groupe, LocalDate date, String heureDebut, String heureFin, String statut, String description) {
        this.groupeId = groupeId;
        this.groupe = groupe;
        this.date = date;
        this.heureDebut = heureDebut;
        this.heureFin = heureFin;
        this.statut = statut;
        this.description = description;
    }

    public int getGroupeId() {
        return groupeId;
    }

    public String getGroupe() {
        return groupe;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getHeureDebut() {
        return heureDebut;
    }

    public String getHeureFin() {
        return heureFin;
    }

    public String getStatut() {
        return statut;
    }

    public String getDescription() {
        return description;
    }
}
