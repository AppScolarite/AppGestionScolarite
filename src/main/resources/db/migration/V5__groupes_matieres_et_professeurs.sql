set identity_insert PERSONNEL on;
insert into PERSONNEL (id_personnel, nom_personnel, prenom_personnel, date_naissance_personnel, email_personnel, telephone_personnel, sexe, adresse, username, mot_de_passe) values
(2, N'Bennis', N'Latifa', '1982-04-17', N'latifa.bennis@gmail.com', N'0625222520', N'Femme', N'36 Rue Ibn Rochd, Océan, Rabat', N'latifa.bennis', N'latifa123'),
(3, N'Kadiri', N'Mounir', '1976-11-02', N'mounir.kadiri@outlook.fr', N'0693404713', N'Homme', N'97 Rue Moulay Ismail, Océan, Rabat', N'mounir.kadiri', N'mounir123');
set identity_insert PERSONNEL off;

set identity_insert GROUPE on;
insert into GROUPE (id_groupe, branche#, niveau#, libelle_grp) values
(5, 1, 1, N'isi 1'),
(6, 1, 2, N'isi 2'),
(7, 1, 5, N'isi 5'),
(8, 2, 2, N'com 2'),
(9, 2, 3, N'com 3'),
(10, 3, 1, N'mtd 1'),
(11, 3, 2, N'mtd 2'),
(12, 3, 3, N'mtd 3');
set identity_insert GROUPE off;

set identity_insert MATIERE on;
insert into MATIERE (id_matiere, LBL_Matiere, Date_Ajout, Coeff) values
(8, N'Algorithmique', '2020-09-07', 5),
(9, N'Mathématiques', '2020-09-07', 4),
(10, N'Systèmes d''exploitation', '2020-09-07', 4),
(11, N'Réseaux informatiques', '2020-09-07', 4),
(12, N'Développement Web', '2020-09-07', 5),
(13, N'Génie logiciel', '2020-09-07', 4),
(14, N'Sécurité informatique', '2020-09-07', 3),
(15, N'Techniques de vente', '2020-09-07', 5),
(16, N'Droit commercial', '2020-09-07', 3),
(17, N'Économie générale', '2020-09-07', 4),
(18, N'Communication', '2020-09-07', 3),
(19, N'Logistique', '2020-09-07', 5),
(20, N'Gestion des stocks', '2020-09-07', 4),
(21, N'Statistiques', '2020-09-07', 3);
set identity_insert MATIERE off;

insert into PROFESSEUR (Code_Pro_Nationnal, Cin, Nom, Prenom, Date_Naissance, Date_Commencement_Contrat, Type_Contrat, Email, Telephone, sexe, Adresse, Situation_Familliale, username, mot_de_passe) values
(N'P8', N'BK482614', N'Bennani', N'Hiba', '1975-06-05', '2009-09-15', N'CDI', N'hiba.bennani64@gmail.com', N'0711924308', N'Femme', N'74 Boulevard Abdelkrim Al Khattabi, Massira, Témara', N'divorcé(e)', N'hiba.bennani', N'hiba123'),
(N'P9', N'BE187468', N'Benali', N'Houda', '1983-06-24', '2013-09-15', N'CDI', N'houda.benali@hotmail.com', N'0727720252', N'Femme', N'32 Boulevard Hassan II, Hay Salam, Salé', N'Celibataire', N'houda.benali', N'houda123'),
(N'P10', N'AB125702', N'Zouiten', N'Hanane', '1981-10-18', '2015-09-19', N'CDD', N'hanane.zouiten@gmail.com', N'0612542706', N'Femme', N'16 Rue Ibn Rochd, Massira, Témara', N'Marié(e)', N'hanane.zouiten', N'hanane123'),
(N'P11', N'AE738581', N'Haddad', N'Malak', '1983-05-10', '2019-09-05', N'CDD', N'malak.haddad@gmail.com', N'0632960183', N'Femme', N'56 Rue Oued Ziz, Centre, Mohammedia', N'divorcé(e)', N'malak.haddad', N'malak123'),
(N'P12', N'G109108', N'Rahmouni', N'Reda', '1978-01-23', '2014-09-27', N'CDD', N'reda.rahmouni@hotmail.com', N'0666252880', N'Homme', N'16 Rue Zellaqa, Agdal, Rabat', N'Celibataire', N'reda.rahmouni', N'reda123'),
(N'P13', N'AB523294', N'Fikri', N'Yousra', '1981-02-13', '2018-09-11', N'CDI', N'yousra.fikri@gmail.com', N'0645471774', N'Femme', N'70 Rue Tarik Ibn Ziad, Maarif, Casablanca', N'Marié(e)', N'yousra.fikri', N'yousra123'),
(N'P14', N'AB160994', N'Charaf', N'Hafsa', '1992-12-24', '2017-09-03', N'CDI', N'hafsa.charaf@outlook.fr', N'0664779160', N'Femme', N'110 Rue Zellaqa, Océan, Rabat', N'Celibataire', N'hafsa.charaf', N'hafsa123'),
(N'P15', N'BK199865', N'Kadiri', N'Abdellah', '1972-07-07', '2015-09-02', N'CDD', N'abdellah.kadiri@hotmail.com', N'0723253437', N'Homme', N'67 Rue Ibn Khaldoun, Massira, Témara', N'Celibataire', N'abdellah.kadiri', N'abdellah123'),
(N'P16', N'J313866', N'Rhazi', N'Bilal', '1983-02-13', '2020-09-24', N'CDI', N'bilal.rhazi@gmail.com', N'0647396960', N'Homme', N'58 Avenue Allal Ben Abdellah, Agdal, Rabat', N'Marié(e)', N'bilal.rhazi', N'bilal123'),
(N'P17', N'J82013', N'Benjelloun', N'Ilham', '1988-08-17', '2019-09-08', N'CDD', N'ilham.benjelloun@yahoo.fr', N'0787195443', N'Femme', N'42 Rue Abou Bakr Essedik, Centre, Skhirat', N'Marié(e)', N'ilham.benjelloun', N'ilham123'),
(N'P18', N'AE685513', N'Hajji', N'Basma', '1971-06-28', '2010-09-06', N'CDD', N'basma.hajji@yahoo.fr', N'0715433457', N'Femme', N'71 Boulevard Hassan II, Massira, Témara', N'Marié(e)', N'basma.hajji', N'basma123'),
(N'P19', N'BK128269', N'Ouali', N'Mustapha', '1993-04-26', '2019-09-05', N'CDD', N'mustapha.ouali12@gmail.com', N'0661157479', N'Homme', N'42 Avenue Mohammed V, Hay Riad, Rabat', N'Marié(e)', N'mustapha.ouali', N'mustapha123'),
(N'P20', N'G700114', N'Sefrioui', N'Mounir', '1985-09-11', '2016-09-03', N'CDI', N'mounir.sefrioui72@outlook.fr', N'0648146105', N'Homme', N'107 Boulevard Abdelkrim Al Khattabi, Massira, Témara', N'Marié(e)', N'mounir.sefrioui', N'mounir123'),
(N'P21', N'G177201', N'Chami', N'Nabil', '1983-04-25', '2011-09-24', N'CDD', N'nabil.chami57@outlook.fr', N'0613359360', N'Homme', N'71 Boulevard Abdelkrim Al Khattabi, Tabriquet, Salé', N'Marié(e)', N'nabil.chami', N'nabil123'),
(N'P22', N'A141110', N'Daoudi', N'Nabil', '1983-05-25', '2009-09-12', N'CDI', N'nabil.daoudi@outlook.fr', N'0782357932', N'Homme', N'34 Rue Oued Ziz, Agdal, Rabat', N'Marié(e)', N'nabil.daoudi', N'nabil123'),
(N'P23', N'AE455468', N'Sefrioui', N'Younes', '1987-08-26', '2013-09-13', N'CDI', N'younes.sefrioui@outlook.fr', N'0601241303', N'Homme', N'21 Rue Tarik Ibn Ziad, Centre, Skhirat', N'Marié(e)', N'younes.sefrioui', N'younes123'),
(N'P24', N'BE576636', N'Touimi', N'Ilyas', '1973-09-22', '2019-09-07', N'CDI', N'ilyas.touimi@hotmail.com', N'0697239351', N'Homme', N'103 Rue Ibn Rochd, Massira, Témara', N'Celibataire', N'ilyas.touimi', N'ilyas123'),
(N'P25', N'AE506573', N'Ait Benali', N'Nabil', '1992-12-17', '2019-09-13', N'CDI', N'nabil.aitbenali@gmail.com', N'0635287952', N'Homme', N'77 Rue Ibn Khaldoun, Centre, Mohammedia', N'divorcé(e)', N'nabil.aitbenali', N'nabil123'),
(N'P26', N'AB586953', N'Essaadi', N'Othmane', '1988-07-16', '2016-09-03', N'CDI', N'othmane.essaadi70@gmail.com', N'0777416341', N'Homme', N'86 Rue Patrice Lumumba, Yacoub El Mansour, Rabat', N'Marié(e)', N'othmane.essaadi', N'othmane123'),
(N'P27', N'BK783203', N'Lahlou', N'Siham', '1980-10-12', '2009-09-06', N'CDI', N'siham.lahlou@gmail.com', N'0651380732', N'Femme', N'114 Rue Al Massira, Wifak, Témara', N'Celibataire', N'siham.lahlou', N'siham123');

insert into ENSEIGNEMENT (professeur#, groupe#, matiere#) values
(N'P8', 1, 12),
(N'P9', 1, 13),
(N'P9', 2, 13),
(N'P10', 2, 14),
(N'P11', 3, 15),
(N'P12', 3, 17),
(N'P13', 4, 19),
(N'P14', 4, 20),
(N'P1', 5, 1),
(N'P15', 5, 5),
(N'P16', 5, 8),
(N'P17', 5, 9),
(N'P18', 5, 10),
(N'P19', 6, 1),
(N'P15', 6, 5),
(N'P16', 6, 8),
(N'P17', 6, 9),
(N'P20', 6, 11),
(N'P8', 6, 12),
(N'P2', 7, 2),
(N'P15', 7, 5),
(N'P9', 7, 13),
(N'P10', 7, 14),
(N'P21', 8, 5),
(N'P6', 8, 6),
(N'P11', 8, 15),
(N'P22', 8, 16),
(N'P23', 8, 18),
(N'P24', 9, 6),
(N'P7', 9, 7),
(N'P22', 9, 16),
(N'P12', 9, 17),
(N'P23', 9, 18),
(N'P19', 10, 1),
(N'P21', 10, 5),
(N'P7', 10, 7),
(N'P13', 10, 19),
(N'P25', 10, 21),
(N'P21', 11, 5),
(N'P13', 11, 19),
(N'P14', 11, 20),
(N'P25', 11, 21),
(N'P26', 12, 7),
(N'P23', 12, 18),
(N'P27', 12, 19),
(N'P14', 12, 20);

insert into ALERT_CONTROLE (groupe#, date_control, heure_debut, heure_fin, statut, description_control) values
(5, '2020-10-14', N'10:15', N'12:15', N'Fixe', N'Par Mr/Mme Benjelloun Ilham' + char(10) + N'Contrôle de Mathématiques : suites, limites et dérivées.'),
(5, '2020-10-22', N'10:15', N'12:15', N'Modifiable', N'Par Mr/Mme Rhazi Bilal' + char(10) + N'Contrôle d''Algorithmique : tris, récursivité et complexité.'),
(6, '2020-10-26', N'08:30', N'10:30', N'Fixe', N'Par Mr/Mme Bennani Hiba' + char(10) + N'Contrôle de Développement Web : HTML, CSS et formulaires PHP.'),
(6, '2020-10-21', N'16:00', N'17:30', N'Fixe', N'Par Mr/Mme Benjelloun Ilham' + char(10) + N'Contrôle de Mathématiques : suites, limites et dérivées.'),
(7, '2020-10-28', N'08:30', N'10:30', N'Fixe', N'Par Mr/Mme Benali Houda' + char(10) + N'Contrôle de Génie logiciel : diagrammes UML et cycle en V.'),
(7, '2020-10-12', N'10:15', N'12:15', N'Fixe', N'Par Mr/Mme Zouiten Hanane' + char(10) + N'Contrôle de Sécurité informatique : chiffrement et authentification.'),
(8, '2020-10-26', N'08:30', N'10:30', N'Modifiable', N'Par Mr/Mme Haddad Malak' + char(10) + N'Contrôle de Techniques de vente : argumentaire et traitement des objections.'),
(8, '2020-10-30', N'14:00', N'16:00', N'Modifiable', N'Par Mr/Mme Daoudi Nabil' + char(10) + N'Contrôle de Droit commercial : contrats commerciaux et fonds de commerce.'),
(9, '2020-10-19', N'08:30', N'10:30', N'Modifiable', N'Par Mr/Mme Rahmouni Reda' + char(10) + N'Contrôle d''Économie générale : offre, demande et formation des prix.'),
(9, '2020-10-19', N'10:15', N'12:15', N'Fixe', N'Par Mr/Mme Daoudi Nabil' + char(10) + N'Contrôle de Droit commercial : contrats commerciaux et fonds de commerce.'),
(10, '2020-10-22', N'16:00', N'17:30', N'Fixe', N'Par Mr/Mme Fikri Yousra' + char(10) + N'Contrôle de Logistique : chaîne logistique et transport.'),
(10, '2020-10-30', N'10:15', N'12:15', N'Fixe', N'Par Mr/Mme Ait Benali Nabil' + char(10) + N'Contrôle de Statistiques : moyenne, médiane et écart-type.'),
(11, '2020-10-23', N'16:00', N'17:30', N'Fixe', N'Par Mr/Mme Charaf Hafsa' + char(10) + N'Contrôle de Gestion des stocks : méthodes FIFO, LIFO et CMUP.'),
(11, '2020-10-28', N'16:00', N'17:30', N'Modifiable', N'Par Mr/Mme Ait Benali Nabil' + char(10) + N'Contrôle de Statistiques : moyenne, médiane et écart-type.'),
(12, '2020-10-19', N'10:15', N'12:15', N'Modifiable', N'Par Mr/Mme Charaf Hafsa' + char(10) + N'Contrôle de Gestion des stocks : méthodes FIFO, LIFO et CMUP.'),
(12, '2020-10-20', N'14:00', N'16:00', N'Modifiable', N'Par Mr/Mme Lahlou Siham' + char(10) + N'Contrôle de Logistique : chaîne logistique et transport.');

insert into ACTUALITE (sujet, description_actualite, ajoute_par_personnel#) values
(N'Journée portes ouvertes', N'L''établissement organise sa journée portes ouvertes le samedi 7 novembre de 9h à 16h. Les étudiants volontaires pour l''accueil peuvent s''inscrire à la scolarité.', 2),
(N'Carte étudiant 2020-2021', N'Les nouvelles cartes étudiant sont disponibles au bureau de la scolarité. Merci de vous munir d''une pièce d''identité pour le retrait.', 2),
(N'Club informatique', N'Le club informatique reprend ses activités chaque mercredi à 16h en salle B05 : ateliers Git, Linux et préparation aux hackathons.', 3),
(N'Examens du 1er semestre', N'Les examens du premier semestre se dérouleront du 18 au 29 janvier 2021. Le planning détaillé sera publié début janvier.', 3),
(N'Bourses d''excellence', N'Les dossiers de candidature aux bourses d''excellence sont à déposer avant le 30 novembre, accompagnés des relevés de notes de l''année précédente.', 1);
