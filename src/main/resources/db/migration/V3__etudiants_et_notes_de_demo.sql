set identity_insert MATIERE on;
insert into MATIERE (id_matiere, LBL_Matiere, Date_Ajout, Coeff) values
(3, N'Java', '2020-09-07', 6),
(4, N'Bases de données', '2020-09-07', 5),
(5, N'Anglais', '2020-09-07', 3),
(6, N'Marketing', '2020-09-07', 4),
(7, N'Comptabilité', '2020-09-07', 4);
set identity_insert MATIERE off;

insert into PROFESSEUR (Code_Pro_Nationnal, Cin, Nom, Prenom, Date_Naissance, Date_Commencement_Contrat, Type_Contrat, Email, Telephone, sexe, Adresse, Situation_Familliale, username, mot_de_passe) values
(N'P3', N'G4521', N'Bennani', N'Karim', '1984-03-12', '2016-09-01', N'CDI', N'karim.bennani@gmail.com', N'0661234587', N'Homme', N'15 rue Moulay Youssef, Rabat', N'Marié(e)', N'kbennani', N'kbennani123'),
(N'P4', N'AB78213', N'Alaoui', N'Salma', '1990-11-04', '2019-09-02', N'CDD', N'salma.alaoui@gmail.com', N'0662457812', N'Femme', N'3 rue Sebou, Salé', N'Celibataire', N'salaoui', N'salaoui123'),
(N'P5', N'A985412', N'Tazi', N'Youssef', '1979-06-21', '2012-09-03', N'CDI', N'youssef.tazi@gmail.com', N'0663784521', N'Homme', N'22 bd Al Massira, Rabat', N'Marié(e)', N'ytazi', N'ytazi123'),
(N'P6', N'BK45120', N'Chraibi', N'Nadia', '1987-01-30', '2017-02-01', N'CDI', N'nadia.chraibi@gmail.com', N'0664125896', N'Femme', N'6 rue Oued Ziz, Temara', N'divorcé(e)', N'nchraibi', N'nchraibi123'),
(N'P7', N'C741258', N'Fassi', N'Omar', '1992-08-17', '2020-09-01', N'CDD', N'omar.fassi@gmail.com', N'0665987413', N'Homme', N'19 rue Al Kods, Kénitra', N'Celibataire', N'ofassi', N'ofassi123');

insert into ENSEIGNEMENT (professeur#, groupe#, matiere#) values
(N'P1', 3, 1),
(N'P3', 1, 3),
(N'P3', 2, 3),
(N'P4', 1, 4),
(N'P4', 2, 4),
(N'P5', 2, 5),
(N'P5', 3, 5),
(N'P5', 4, 5),
(N'P6', 3, 6),
(N'P6', 4, 6),
(N'P7', 4, 7);

insert into ETUDIANT (code_massar, nom, prenom, date_naissance, date_inscription, email, telephone, a_deja_redouble, sexe, adresse, groupe#, username, mot_de_passe) values
(N'H2041', N'El Amrani', N'Yassine', '1999-04-11', '2019-09-16', N'yassine.elamrani@gmail.com', N'0670112233', 0, N'Homme', N'10 rue Tensift, Rabat', 2, N'yassine', N'yassine123'),
(N'H2087', N'Benjelloun', N'Sara', '1999-12-02', '2019-09-16', N'sara.benjelloun@gmail.com', N'0670224466', 0, N'Femme', N'3 rue Errachidia, Salé', 2, N'sara', N'sara123'),
(N'H2113', N'Ouazzani', N'Mehdi', '1998-07-23', '2019-09-16', N'mehdi.ouazzani@gmail.com', N'0670335599', 1, N'Homme', N'28 av. de France, Rabat', 2, N'mehdi', N'mehdi123'),
(N'H2156', N'Lahlou', N'Imane', '1999-02-14', '2019-09-16', N'imane.lahlou@gmail.com', N'0670446688', 0, N'Femme', N'12 rue Ouarzazate, Temara', 2, N'imane', N'imane123'),
(N'H3021', N'Berrada', N'Khalid', '2002-05-09', '2020-09-14', N'khalid.berrada@gmail.com', N'0671557711', 0, N'Homme', N'5 rue Azilal, Rabat', 3, N'khalid', N'khalid123'),
(N'H3048', N'Idrissi', N'Fatima-Zahra', '2002-10-30', '2020-09-14', N'fatimazahra.idrissi@gmail.com', N'0671668822', 0, N'Femme', N'17 rue Chefchaouen, Salé', 3, N'fatimazahra', N'fatimazahra123'),
(N'H3075', N'Kettani', N'Anas', '2001-03-18', '2020-09-14', N'anas.kettani@gmail.com', N'0671779933', 1, N'Homme', N'9 rue Essaouira, Rabat', 3, N'anas', N'anas123'),
(N'H3102', N'Sqalli', N'Hajar', '2002-01-07', '2020-09-14', N'hajar.sqalli@gmail.com', N'0671881144', 0, N'Femme', N'21 rue Nador, Kénitra', 3, N'hajar', N'hajar123'),
(N'H3129', N'Naciri', N'Rachid', '2002-08-25', '2020-09-14', N'rachid.naciri@gmail.com', N'0671992255', 0, N'Homme', N'2 rue Tiznit, Temara', 3, N'rachid', N'rachid123'),
(N'H4013', N'Bouzidi', N'Zakaria', '1998-09-03', '2019-09-16', N'zakaria.bouzidi@gmail.com', N'0672113366', 0, N'Homme', N'33 bd Bir Anzarane, Rabat', 4, N'zakaria', N'zakaria123'),
(N'H4046', N'Cherkaoui', N'Leila', '1999-06-16', '2019-09-16', N'leila.cherkaoui@gmail.com', N'0672224477', 0, N'Femme', N'8 rue Khouribga, Salé', 4, N'leila', N'leila123'),
(N'H4079', N'Mansouri', N'Ilyas', '1998-11-27', '2019-09-16', N'ilyas.mansouri@gmail.com', N'0672335588', 1, N'Homme', N'14 rue Settat, Rabat', 4, N'ilyas', N'ilyas123'),
(N'H4105', N'Rami', N'Ghita', '1999-01-19', '2019-09-16', N'ghita.rami@gmail.com', N'0672446699', 0, N'Femme', N'26 rue Berkane, Temara', 4, N'ghita', N'ghita123'),
(N'H4138', N'Tahiri', N'Soufiane', '1999-05-05', '2019-09-16', N'soufiane.tahiri@gmail.com', N'0672557700', 0, N'Homme', N'7 rue Ifni, Kénitra', 4, N'soufiane', N'soufiane123');

insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 15.25, N'H1197');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 17, N'H1197');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 16, N'H1197');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 12.25, N'H1197');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 16, N'H1197');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 11.75, N'H1197');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 11.25, N'H1278');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 13.75, N'H1278');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 14, N'H1278');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 17, N'H1278');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 10.75, N'H1278');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 11.25, N'H1278');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 16.25, N'H1278');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 15.5, N'H1278');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 14.5, N'H1958');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 9.75, N'H1958');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 11.5, N'H1958');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 12.25, N'H1958');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 17.5, N'H1958');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 14, N'H1958');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 13.75, N'H1958');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 11.25, N'H1958');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 14.5, N'H1958');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 8.75, N'H1958');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 18.25, N'H1958');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 16.25, N'H1958');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 11, N'H1697');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 10.25, N'H1697');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 7.75, N'H1697');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 9.75, N'H1697');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 9.25, N'H1697');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 14, N'H1697');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 7.5, N'H1697');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 11.25, N'H1697');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 8, N'H1697');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 8.25, N'H1697');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 8.5, N'H1697');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 6.75, N'H1697');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 16.75, N'H3987');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 8.75, N'H3987');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 15, N'H3987');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 9.25, N'H3987');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 9.5, N'H3987');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 14.5, N'H3987');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 13.75, N'H3987');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 10.75, N'H3987');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 11.5, N'H3987');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 8, N'H3987');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 12, N'H3987');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 12, N'H3987');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 10.75, N'H4877');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 17.25, N'H4877');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 12, N'H4877');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 5, N'H4877');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 11.5, N'H4877');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 10.5, N'H4877');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 12.5, N'H4877');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 11, N'H4877');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 15.5, N'H4877');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 5.25, N'H4877');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 11, N'H4877');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 9.25, N'H4877');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 15.25, N'H55439');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 11, N'H55439');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 14, N'H55439');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 11, N'H55439');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 11.5, N'H55439');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 13.75, N'H55439');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 11.5, N'H55439');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 15.75, N'H55439');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 9.25, N'H55439');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 10.25, N'H55439');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 14.25, N'H55439');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 9.75, N'H55439');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 10.25, N'H9173');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 9.5, N'H9173');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 16.5, N'H9173');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 11.75, N'H9173');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 12.75, N'H9173');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 17, N'H9173');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 14, N'H9173');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 13.5, N'H9173');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 17.75, N'H9173');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 10, N'H9173');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 15.75, N'H9173');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 11.5, N'H9173');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 10, N'H9821');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 7.5, N'H9821');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 9.25, N'H9821');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 8.5, N'H9821');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 8.75, N'H9821');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 12.75, N'H9821');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 13, N'H9821');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 12, N'H9821');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 11.75, N'H9821');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 8, N'H9821');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 11.75, N'H9821');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 10.25, N'H9821');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 18, N'H9971');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 13.25, N'H9971');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 13.25, N'H9971');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 14.5, N'H9971');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 10.5, N'H9971');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (2, 12.25, N'H9971');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 14.75, N'H9971');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 16.5, N'H9971');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 13, N'H9971');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 19.25, N'H9971');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 10.25, N'H9971');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 13.25, N'H9971');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 12.75, N'H6746');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 9.25, N'H6746');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 9.75, N'H6746');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 14.5, N'H6746');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 11, N'H6746');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 11.75, N'H6746');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 10.5, N'H6746');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 15.25, N'H6746');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 7.75, N'H6746');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 10.75, N'H2041');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 10.75, N'H2041');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 11, N'H2041');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 9.5, N'H2041');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 7.75, N'H2041');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 5.25, N'H2041');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 8.75, N'H2041');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 6.75, N'H2041');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 12.5, N'H2041');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 19.5, N'H2087');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 12.25, N'H2087');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 15, N'H2087');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 11, N'H2087');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 12, N'H2087');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 18.25, N'H2087');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 13, N'H2087');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 15, N'H2087');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 12, N'H2087');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 12.25, N'H2113');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 9.5, N'H2113');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 13.75, N'H2113');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 9.25, N'H2113');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 12.25, N'H2113');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 12.75, N'H2113');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 16.25, N'H2113');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 9.75, N'H2113');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 9, N'H2113');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 11.25, N'H2156');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 14, N'H2156');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (3, 11.5, N'H2156');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 15, N'H2156');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 12, N'H2156');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (4, 10.25, N'H2156');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 14.25, N'H2156');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 10.25, N'H2156');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 12.5, N'H2156');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 13, N'H3021');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 8.5, N'H3021');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 8.75, N'H3021');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 12, N'H3021');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 12.5, N'H3021');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 10.5, N'H3021');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 12, N'H3021');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 13.75, N'H3021');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 10.5, N'H3021');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 7.75, N'H3048');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 7, N'H3048');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 11, N'H3048');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 6, N'H3048');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 11.25, N'H3048');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 3, N'H3048');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 10.75, N'H3048');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 6.25, N'H3048');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 9, N'H3048');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 11.5, N'H3075');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 14.25, N'H3075');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 10.75, N'H3075');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 13.75, N'H3075');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 14.5, N'H3075');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 13.75, N'H3075');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 15.25, N'H3075');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 10.75, N'H3075');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 13.25, N'H3075');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 7.25, N'H3102');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 10, N'H3102');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 11.25, N'H3102');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 5.25, N'H3102');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 9.5, N'H3102');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 11.5, N'H3102');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 9, N'H3102');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 4, N'H3102');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 9.75, N'H3102');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 16.25, N'H3129');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 11.75, N'H3129');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (1, 14.25, N'H3129');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 17.5, N'H3129');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 13.75, N'H3129');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 15.75, N'H3129');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 15.5, N'H3129');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 16.25, N'H3129');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 19.25, N'H3129');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 14.5, N'H4013');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 15.25, N'H4013');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 12, N'H4013');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 15.5, N'H4013');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 17.5, N'H4013');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 9.75, N'H4013');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (7, 9, N'H4013');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (7, 14, N'H4013');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (7, 15.25, N'H4013');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 14.25, N'H4046');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 9.25, N'H4046');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 11.75, N'H4046');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 14, N'H4046');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 9.75, N'H4046');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 7.5, N'H4046');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (7, 9.5, N'H4046');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (7, 9.75, N'H4046');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (7, 15.5, N'H4046');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 10, N'H4079');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 10.75, N'H4079');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 8, N'H4079');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 8.75, N'H4079');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 8, N'H4079');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 12.25, N'H4079');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (7, 12.5, N'H4079');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (7, 12, N'H4079');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (7, 9.5, N'H4079');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 17.25, N'H4105');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 11.75, N'H4105');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 10.5, N'H4105');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 12.25, N'H4105');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 16.25, N'H4105');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 12.75, N'H4105');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (7, 17.5, N'H4105');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (7, 14, N'H4105');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (7, 12.5, N'H4105');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 11.25, N'H4138');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 11.25, N'H4138');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (5, 13, N'H4138');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 9.75, N'H4138');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 7.75, N'H4138');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (6, 8.75, N'H4138');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (7, 9, N'H4138');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (7, 8.5, N'H4138');
insert into NOTE (matiere#, Valeur_Note, etudiant_) values (7, 11.25, N'H4138');
