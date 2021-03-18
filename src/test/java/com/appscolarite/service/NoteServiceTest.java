package com.appscolarite.service;

import com.appscolarite.model.Matiere;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NoteServiceTest {

    @Test
    void moyenneArrondieADeuxDecimales() {
        assertEquals(13.83, NoteService.moyenne(15.0, 9.0, 17.5));
    }

    @Test
    void moyenneIgnoreLesControlesNonPasses() {
        assertEquals(12.0, NoteService.moyenne(10.0, null, 14.0));
        assertNull(NoteService.moyenne(null, null, null));
    }

    @Test
    void moyenneGeneralePondereeParCoefficient() {
        Map<Matiere, Double[]> notes = new LinkedHashMap<>();
        notes.put(new Matiere(1, "Java", 2), new Double[]{10.0, 14.0, null});
        notes.put(new Matiere(2, "Anglais", 1), new Double[]{18.0, null, null});
        notes.put(new Matiere(3, "Réseaux", 3), new Double[]{null, null, null});
        assertEquals(14.0, NoteService.moyenneGenerale(notes));
    }

    @Test
    void moyenneGeneraleArrondieSansErreurDeVirgule() {
        Map<Matiere, Double[]> notes = new LinkedHashMap<>();
        notes.put(new Matiere(1, "Français", 5), new Double[]{13.0, 7.5, 18.0});
        notes.put(new Matiere(2, "Asp.Net", 9), new Double[]{15.0, 11.25, 13.75});
        notes.put(new Matiere(3, "Java", 6), new Double[]{14.0, 17.0, 10.75});
        notes.put(new Matiere(4, "Bases de données", 5), new Double[]{11.25, 16.25, 15.5});
        notes.put(new Matiere(5, "Développement Web", 5), new Double[]{15.0, 10.5, 13.5});
        notes.put(new Matiere(6, "Génie logiciel", 4), new Double[]{14.0, 8.5, 11.0});
        assertEquals(13.21, NoteService.moyenneGenerale(notes));
    }

    @Test
    void saisieDUneNote() {
        assertEquals(12.5, NoteService.lire(" 12,5 "));
        assertNull(NoteService.lire(""));
        assertThrows(IllegalArgumentException.class, () -> NoteService.lire("21"));
        assertThrows(IllegalArgumentException.class, () -> NoteService.lire("abc"));
    }
}
