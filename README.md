# Gestion de scolarité en JavaFX

[![Build](https://github.com/AppScolarite/AppGestionScolarite/actions/workflows/build.yml/badge.svg)](https://github.com/AppScolarite/AppGestionScolarite/actions/workflows/build.yml)

Application de bureau (Windows, macOS, Linux) de gestion d'un établissement scolaire, reliée à une base SQL Server
centralisée. Trois profils l'utilisent, chacun avec son propre menu : l'administration, les professeurs et les étudiants.

Projet de fin d'année réalisé à quatre, en Java 11 et JavaFX.

![Connexion](imgs/login.png)

## Fonctionnalités

| Profil | Ce qu'il peut faire |
|---|---|
| **Administration** | Publier des actualités ; gérer les étudiants (édition dans le tableau, validation des inscriptions), les groupes, branches et matières ; ajouter et affecter les professeurs ; consulter les statistiques de l'établissement. |
| **Professeur** | Saisir les notes de ses groupes (3 contrôles par matière, moyenne calculée) ; annoncer un contrôle à un groupe ; gérer son profil. |
| **Étudiant** | S'inscrire (en attente de validation) ; consulter ses notes, sa moyenne générale pondérée, son classement dans le groupe et les contrôles annoncés. |

## Lancer l'application

### En une commande, avec Docker

```sh
docker compose up -d --build
```

Ouvrir ensuite http://localhost:6080 : l'application s'affiche dans le navigateur, sur un bureau virtuel.
Docker démarre aussi SQL Server, et les tables comme les données de démonstration se créent au premier lancement
(migrations Flyway).

### Comptes de démonstration

| Profil | Identifiant | Mot de passe |
|---|---|---|
| Administration | `hicham` | `hicham123` |
| Professeur | `Ihsane` | `Ihsane123` |
| Étudiant | `noureddine` | `noureddine123` |

### Sur son poste, avec Maven

Il faut Java 11 ou plus, Maven, et un SQL Server joignable (celui de Docker convient : `docker compose up -d db`
l'expose sur le port `14333`).

```sh
mvn javafx:run          # lancer l'application
mvn verify              # compiler, tester et produire target/gestion-scolarite.jar
```

### Installateurs

Chaque version publiée (tag `v*`) produit dans les
[Releases](https://github.com/AppScolarite/AppGestionScolarite/releases) un `.zip` pour Windows, un `.deb` pour Linux et
un `.dmg` pour macOS, avec Java inclus.

## Connexion à la base

L'application cherche ses paramètres dans cet ordre :

1. les variables d'environnement `DB_URL`, `DB_USER` et `DB_PASSWORD` (utilisées par Docker) ;
2. le fichier `config.properties`, dans `~/.gestion-scolarite/` ou à côté de l'exécutable :

   ```properties
   db.url=jdbc:sqlserver://localhost:1433;databaseName=system_scolarite
   db.user=sa
   db.password=...
   ```

3. sinon `localhost:1433`, utilisateur `sa`.

Si la base est injoignable au démarrage, un formulaire demande le serveur, le port et les identifiants, puis les
enregistre dans `~/.gestion-scolarite/config.properties` une fois la connexion réussie.

## Captures d'écran

| Administration : statistiques | Administration : étudiants |
|---|---|
| ![](imgs/admin-statistiques.png) | ![](imgs/admin-etudiants.png) |

| Professeur : saisie des notes | Étudiant : mes notes |
|---|---|
| ![](imgs/prof-notes.png) | ![](imgs/etudiant-mes-notes.png) |

| Étudiant : statistiques et classement |
|---|
| ![](imgs/etudiant-statistiques.png) |

## Architecture

```
src/main/java/com/appscolarite/
  Launcher, App        point d'entrée et fenêtre principale
  db/                  connexion JDBC, paramètres de connexion, migrations Flyway
  model/               objets métier simples (Etudiant, Professeur, Groupe, Matiere…)
  repository/          un repository JDBC par table (PreparedStatement)
  service/             la logique pure : moyennes, statistiques, hachage des mots de passe
  ui/                  un contrôleur par écran, navigation, dialogues
src/main/resources/
  com/appscolarite/    vues FXML, thème CSS, polices, images
  db/migration/        schéma (V1) et données de démonstration (V2 et suivantes)
src/test/java/         tests JUnit 5 de la logique pure
```

Choix techniques :

- **JavaFX + FXML** pour l'interface, avec un thème CSS commun et des polices embarquées (Lato, Russo One) pour un rendu
  identique sur tous les systèmes.
- **JDBC simple** (sans ORM ni framework) : requêtes paramétrées, et chargements hors du thread de l'interface.
- **Flyway** pour versionner le schéma et les données de démonstration.
- **BCrypt** pour le hachage des mots de passe.
- **Maven** pour le build, **GitHub Actions** pour la compilation et les tests à chaque push.

## Outils

- Analyse et conception : UML, Merise
- Base de données : Microsoft SQL Server 2019, T-SQL
- Langage et interface : Java 11, JavaFX
- Icônes et illustrations : Pichon, Icons8, Font Awesome 5
