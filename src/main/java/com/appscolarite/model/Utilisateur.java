package com.appscolarite.model;

public class Utilisateur {

    private final Role role;
    private final String identifiant;
    private final String nomComplet;

    public Utilisateur(Role role, String identifiant, String nomComplet) {
        this.role = role;
        this.identifiant = identifiant;
        this.nomComplet = nomComplet;
    }

    public Role getRole() {
        return role;
    }

    /** Code Massar, code professeur ou id du personnel selon le rôle. */
    public String getIdentifiant() {
        return identifiant;
    }

    public String getNomComplet() {
        return nomComplet;
    }
}
