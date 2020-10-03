set identity_insert PERSONNEL on;
insert into PERSONNEL (id_personnel, nom_personnel, prenom_personnel, date_naissance_personnel, email_personnel, telephone_personnel, sexe, adresse, username, mot_de_passe) values
(1, N'Hicham', N'Oussama', '1997-01-01', N'hicham@gmail.com', N'0612345768', N'Homme', N'12 rue Ibn Sina, Rabat', N'hicham', N'hicham123');
set identity_insert PERSONNEL off;

set identity_insert BRANCHE on;
insert into BRANCHE (id_branche, libelle_branche, prerequis_note, description_branche) values
(1, N'Isi', 13, N'Ingénierie des systèmes d''information : développement logiciel, bases de données et réseaux.'),
(2, N'Com', 11, N'Commerce : techniques de vente, marketing et gestion de la relation client.'),
(3, N'Mtd', 10, N'Management et techniques de distribution : logistique, gestion des stocks et comptabilité.');
set identity_insert BRANCHE off;

set identity_insert NIVEAU on;
insert into NIVEAU (id_niveau, libelle_niveau, description_niveau) values
(1, N'Niveau 1', N'Première année'),
(2, N'Niveau 2', N'Deuxième année'),
(3, N'Niveau 3', N'Troisième année'),
(4, N'Niveau 4', N'Quatrième année'),
(5, N'Niveau 5', N'Cinquième année');
set identity_insert NIVEAU off;

set identity_insert GROUPE on;
insert into GROUPE (id_groupe, branche#, niveau#, libelle_grp) values
(1, 1, 3, N'isi 3'),
(2, 1, 4, N'isi 4'),
(3, 2, 1, N'com 1'),
(4, 3, 4, N'mtd 4');
set identity_insert GROUPE off;

insert into ETUDIANT (code_massar, nom, prenom, date_naissance, date_inscription, email, telephone, a_deja_redouble, sexe, adresse, groupe#, username, mot_de_passe) values
(N'H1197', N'Yaagoubi', N'Noureddine', '1998-01-16', '2019-09-20', N'noureddine@gmail.com', N'0642833827', 0, N'Homme', N'4 avenue Hassan II, Rabat', 1, N'noureddine', N'noureddine123'),
(N'H1278', N'Saffih', N'Hicham', '1997-08-25', '2019-09-20', N'hicham.saffih@gmail.com', N'0666201747', 0, N'Homme', N'18 rue Tarik, Salé', 1, N'tony', N'tony123'),
(N'H1958', N'Tizniti', N'Ahmed', '1997-07-29', '2020-06-01', N'ahmed@gmail.com', N'0662149873', 1, N'Homme', N'7 rue Agadir, Temara', 1, N'Ahmed', N'moumou123'),
(N'H1697', N'Nourawi', N'Mustafa', '1997-02-26', '2020-06-01', N'mustafa@gmail.com', N'0763851924', 0, N'Homme', N'23 bd Mohammed V, Rabat', 1, N'Mustafa', N'Mustafa123'),
(N'H3987', N'Essirioui', N'Amina', '1997-02-26', '2020-06-01', N'amina@gmail.com', N'0662148753', 0, N'Femme', N'9 rue Fès, Kénitra', 1, N'moumou', N'moumou123'),
(N'H4877', N'Hadiwi', N'Nisrine', '1997-08-25', '2020-06-01', N'nisrine@gmail.com', N'0684793215', 0, N'Femme', N'31 rue Oujda, Rabat', 1, N'Nisrine', N'Nisrine123'),
(N'H55439', N'Abdlawi', N'Adam', '1995-05-02', '2020-06-01', N'adam@gmail.com', N'0598721674', 0, N'Homme', N'5 rue Tanger, Salé', 1, N'Adam', N'Adam123'),
(N'H6746', N'Berber', N'Israe', '2001-06-05', '2020-06-01', N'israe@gmail.com', N'0636789415', 0, N'Femme', N'14 rue Meknès, Rabat', 2, N'israe', N'israe123'),
(N'H9173', N'Aamari', N'Roqaya', '1995-02-15', '2020-06-01', N'roqaya@gmail.com', N'0674923641', 0, N'Femme', N'2 rue Safi, Temara', 1, N'Roqaya', N'Roqaya123'),
(N'H9821', N'Bekkay', N'Nihal', '1996-06-09', '2020-06-01', N'nihal@gmail.com', N'0598721634', 1, N'Femme', N'40 bd Zerktouni, Rabat', 1, N'Nihal', N'Nihal123'),
(N'H9971', N'Nhari', N'Lina', '1996-06-09', '2020-06-01', N'lina@gmail.com', N'0598721635', 1, N'Femme', N'11 rue Larache, Salé', 1, N'Lina', N'Lina123');

insert into PROFESSEUR (Code_Pro_Nationnal, Cin, Nom, Prenom, Date_Naissance, Date_Commencement_Contrat, Type_Contrat, Email, Telephone, sexe, Adresse, Situation_Familliale, username, mot_de_passe) values
(N'P1', N'F123', N'El Ibrahimi', N'Israe', '1995-01-01', '2020-02-28', N'CDI', N'israe.elibrahimi@gmail.com', N'0606060606', N'Femme', N'8 rue Ifrane, Rabat', N'Celibataire', N'israe', N'ctor123'),
(N'P2', N'F198', N'Elsah', N'Ihsane', '1995-01-01', '2020-02-28', N'CDI', N'ihsane@gmail.com', N'0687452190', N'Femme', N'27 rue Taza, Rabat', N'Celibataire', N'Ihsane', N'Ihsane123');

set identity_insert MATIERE on;
insert into MATIERE (id_matiere, LBL_Matiere, Date_Ajout, Coeff) values
(1, N'Français', '2020-05-28', 5),
(2, N'Asp.Net', '2020-05-28', 9);
set identity_insert MATIERE off;

insert into ENSEIGNEMENT (professeur#, groupe#, matiere#) values
(N'P1', 1, 1),
(N'P2', 1, 2);

-- Un insert par note : via le trigger INSTEAD OF, un insert multiple ne garantit pas l'ordre des id_note (= ordre des contrôles).
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 15, N'H1197');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 9, N'H1197');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 17.5, N'H1197');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 15.5, N'H1197');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 12.75, N'H1197');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 14, N'H1197');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 13, N'H1278');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 7.5, N'H1278');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 18, N'H1278');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 15, N'H1278');
