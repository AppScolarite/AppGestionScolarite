package com.appscolarite.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MotDePasseServiceTest {

    @Test
    void verificationDuMotDePasseHache() {
        String hachage = MotDePasseService.hacher("hicham123");
        assertTrue(MotDePasseService.verifier("hicham123", hachage));
        assertFalse(MotDePasseService.verifier("Hicham123", hachage));
        assertNotEquals(hachage, MotDePasseService.hacher("hicham123"));
    }

    @Test
    void motDePasseEnClairRefuse() {
        assertFalse(MotDePasseService.verifier("hicham123", "hicham123"));
        assertFalse(MotDePasseService.verifier("hicham123", null));
    }
}
