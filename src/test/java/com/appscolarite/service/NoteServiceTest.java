package com.appscolarite.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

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
}
