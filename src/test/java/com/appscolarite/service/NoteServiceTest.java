package com.appscolarite.service;

import org.junit.jupiter.api.Test;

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
    void saisieDUneNote() {
        assertEquals(12.5, NoteService.lire(" 12,5 "));
        assertNull(NoteService.lire(""));
        assertThrows(IllegalArgumentException.class, () -> NoteService.lire("21"));
        assertThrows(IllegalArgumentException.class, () -> NoteService.lire("abc"));
    }
}
