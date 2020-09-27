package com.appscolarite;

// Point d'entrée du jar : une classe qui étend Application ne peut pas être lancée depuis le classpath.
public class Launcher {

    public static void main(String[] args) {
        App.main(args);
    }
}
