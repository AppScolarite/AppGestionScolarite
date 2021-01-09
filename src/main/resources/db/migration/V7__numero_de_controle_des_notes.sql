drop trigger ChECK_ETD
GO

alter table NOTE add numero_controle int
GO

update n set numero_controle = r.rang
from NOTE n
join (select id_note, row_number() over (partition by etudiant_, matiere# order by id_note) as rang from NOTE) r
	on r.id_note = n.id_note
GO

alter table NOTE alter column numero_controle int not null
alter table NOTE alter column etudiant_ varchar(20) not null
GO

alter table NOTE add
	constraint FK_NOTE_ETUDIANT foreign key (etudiant_) references ETUDIANT (code_massar),
	constraint UQ_NOTE_CONTROLE unique (etudiant_, matiere#, numero_controle),
	constraint CK_NOTE_CONTROLE check (numero_controle between 1 and 3),
	constraint CK_NOTE_VALEUR check (Valeur_Note between 0 and 20)
GO
