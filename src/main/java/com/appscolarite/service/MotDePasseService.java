package com.appscolarite.service;

import org.mindrot.jbcrypt.BCrypt;

public final class MotDePasseService {

    private MotDePasseService() {
    }

    public static String hacher(String motDePasse) {
        return BCrypt.hashpw(motDePasse, BCrypt.gensalt());
    }

    /** Vrai si le mot de passe correspond au hachage ; faux pour une valeur qui n'est pas un hachage BCrypt. */
    public static boolean verifier(String motDePasse, String hachage) {
        return hachage != null && hachage.startsWith("$2a$") && BCrypt.checkpw(motDePasse, hachage);
    }
}
