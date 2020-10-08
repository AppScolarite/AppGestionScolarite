insert into ACTUALITE (sujet, description_actualite, ajoute_par_personnel#) values
(N'Rentrée 2020-2021', N'Les cours reprennent le lundi 14 septembre en présentiel, par demi-groupes. Le port du masque est obligatoire dans l''établissement.', 1),
(N'Bibliothèque', N'La bibliothèque est ouverte du lundi au vendredi de 9h à 17h. Les emprunts se font sur présentation de la carte étudiant.', 1),
(N'Stages de fin d''année', N'Les conventions de stage doivent être déposées à la scolarité avant le 15 décembre. Les offres reçues sont affichées au bureau des stages.', 1);

insert into ALERT_CONTROLE (groupe#, date_control, heure_debut, heure_fin, statut, description_control) values
(1, '2020-10-21', N'09:00', N'11:00', N'Fixe', N'Par Mr/Mme Elsah Ihsane' + char(10) + N'Contrôle 1 d''Asp.Net en salle B12 : Razor Pages et Entity Framework.'),
(1, '2020-10-28', N'14:00', N'15:30', N'Modifiable', N'Par Mr/Mme Bennani Karim' + char(10) + N'Contrôle de Java sur les collections et les exceptions, documents non autorisés.'),
(3, '2020-10-23', N'10:00', N'11:00', N'Fixe', N'Par Mr/Mme Tazi Youssef' + char(10) + N'Test d''anglais : compréhension écrite et vocabulaire commercial.'),
(4, '2020-10-27', N'08:30', N'10:30', N'Modifiable', N'Par Mr/Mme Fassi Omar' + char(10) + N'Contrôle de comptabilité générale : bilan et compte de résultat.');
