package com.appscolarite.service;

import com.appscolarite.model.ClassementViewModel;
import com.appscolarite.model.Matiere;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class StatistiqueServiceTest {

    @Test
    void moyennesGeneralesSansLesEtudiantsSansNote() {
        Matiere java = new Matiere(1, "Java", 2);
        Map<String, Map<Matiere, Double[]>> notes = new LinkedHashMap<>();
        notes.put("A1", Map.of(java, new Double[]{12.0, 15.0, null}));
        notes.put("B2", Map.of(java, new Double[]{null, null, null}));
        assertEquals(Map.of("A1", 13.5), StatistiqueService.moyennesGenerales(notes));
        assertArrayEquals(new int[]{1, 2}, StatistiqueService.repartir(List.of(13.5, 9.99, 4.0)));
    }

    @Test
    void classementParMoyenneDecroissanteAvecExAequo() {
        List<ClassementViewModel> classement = StatistiqueService.classer(List.of(
                new ClassementViewModel("Alami Sara", 11.0, 0),
                new ClassementViewModel("Bennani Omar", 14.5, 0),
                new ClassementViewModel("Chraibi Ines", 11.0, 0),
                new ClassementViewModel("Daoudi Yassine", 9.75, 0)));
        assertEquals("Bennani Omar", classement.get(0).getNom_complet_etudiant());
        assertEquals(List.of(1, 2, 2, 4), List.of(classement.get(0).getClassement(), classement.get(1).getClassement(),
                classement.get(2).getClassement(), classement.get(3).getClassement()));
        assertEquals("Alami Sara", classement.get(1).getNom_complet_etudiant());
    }
}
