package com.appscolarite.db;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Accès à la base : variables d'environnement, puis config.properties, puis valeurs par défaut. */
public final class ParametresConnexion {

    public static final String SERVEUR_DEFAUT = "localhost";
    public static final int PORT_DEFAUT = 1433;
    public static final String BASE_DEFAUT = "system_scolarite";
    static final String FICHIER = "config.properties";

    private static final Pattern HOTE = Pattern.compile("^jdbc:sqlserver://([^:;]+)(?::(\\d+))?", Pattern.CASE_INSENSITIVE);
    private static final Pattern BASE = Pattern.compile("databaseName=([^;]+)", Pattern.CASE_INSENSITIVE);

    private final String url;
    private final String utilisateur;
    private final String motDePasse;

    public ParametresConnexion(String url, String utilisateur, String motDePasse) {
        this.url = url;
        this.utilisateur = utilisateur;
        this.motDePasse = motDePasse;
    }

    public static ParametresConnexion de(String serveur, int port, String base, String utilisateur, String motDePasse) {
        return new ParametresConnexion("jdbc:sqlserver://" + serveur + ":" + port + ";databaseName=" + base,
                utilisateur, motDePasse);
    }

    public static ParametresConnexion charger() {
        Properties fichier = new Properties();
        // Le premier fichier trouvé l'emporte : celui de l'utilisateur, puis celui à côté de l'exécutable.
        List<Path> candidats = fichiers();
        for (int i = candidats.size() - 1; i >= 0; i--) {
            Path chemin = candidats.get(i);
            if (Files.isRegularFile(chemin)) {
                try (Reader lecteur = Files.newBufferedReader(chemin, StandardCharsets.UTF_8)) {
                    fichier.load(lecteur);
                } catch (IOException e) {
                    System.err.println("Configuration illisible : " + chemin + " (" + e.getMessage() + ")");
                }
            }
        }
        return lire(System.getenv(), fichier);
    }

    static ParametresConnexion lire(Map<String, String> env, Properties fichier) {
        return new ParametresConnexion(
                valeur(env, "DB_URL", fichier, "db.url", de(SERVEUR_DEFAUT, PORT_DEFAUT, BASE_DEFAUT, "", "").url()),
                valeur(env, "DB_USER", fichier, "db.user", "sa"),
                valeur(env, "DB_PASSWORD", fichier, "db.password", ""));
    }

    /** Écrit le fichier de l'utilisateur, toujours modifiable contrairement au dossier d'installation. */
    public void enregistrer() throws IOException {
        Path chemin = fichierUtilisateur();
        Files.createDirectories(chemin.getParent());
        Properties proprietes = new Properties();
        proprietes.setProperty("db.url", url);
        proprietes.setProperty("db.user", utilisateur);
        proprietes.setProperty("db.password", motDePasse);
        try (Writer ecrivain = Files.newBufferedWriter(chemin, StandardCharsets.UTF_8)) {
            proprietes.store(ecrivain, "Connexion à la base de Gestion de scolarité");
        }
    }

    public static Path fichierUtilisateur() {
        return Paths.get(System.getProperty("user.home"), ".gestion-scolarite", FICHIER);
    }

    private static List<Path> fichiers() {
        List<Path> chemins = new ArrayList<>();
        chemins.add(fichierUtilisateur());
        // Propriété posée par le lanceur jpackage : chemin de l'exécutable.
        String executable = System.getProperty("jpackage.app-path");
        if (executable != null) {
            chemins.add(Paths.get(executable).toAbsolutePath().getParent().resolve(FICHIER));
        }
        return chemins;
    }

    private static String valeur(Map<String, String> env, String variable, Properties fichier, String cle, String defaut) {
        String valeur = env.get(variable);
        if (valeur == null || valeur.isEmpty()) {
            valeur = fichier.getProperty(cle);
        }
        return valeur == null || valeur.isEmpty() ? defaut : valeur.trim();
    }

    public String url() {
        return url;
    }

    public String utilisateur() {
        return utilisateur;
    }

    public String motDePasse() {
        return motDePasse;
    }

    public String serveur() {
        Matcher m = HOTE.matcher(url);
        return m.find() ? m.group(1) : SERVEUR_DEFAUT;
    }

    public int port() {
        Matcher m = HOTE.matcher(url);
        return m.find() && m.group(2) != null ? Integer.parseInt(m.group(2)) : PORT_DEFAUT;
    }

    public String base() {
        Matcher m = BASE.matcher(url);
        return m.find() ? m.group(1) : BASE_DEFAUT;
    }
}
