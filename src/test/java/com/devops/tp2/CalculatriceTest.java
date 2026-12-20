package com.devops.tp2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatriceTest {

    private Calculatrice calculatrice;

    @BeforeEach
    void setUp() {
        calculatrice = new Calculatrice();
    }

    @Test
    void testAdditionner() {
        assertEquals(8, calculatrice.additionner(5, 3));
    }

    @Test
    void testSoustraire() {
        assertEquals(2, calculatrice.soustraire(5, 3));
    }

    @Test
    void testMultiplier() {
        assertEquals(15, calculatrice.multiplier(5, 3));
    }

    @Test
    void testDiviser() {
        assertEquals(2.5, calculatrice.diviser(5, 2), 0.0001);
    }

    @Test
    void testAdditionnerNegatifs() {
        assertEquals(-2, calculatrice.additionner(-5, 3));
    }

    @Test
    void testDiviserParZero() {
        assertThrows(IllegalArgumentException.class, () -> calculatrice.diviser(10, 0));
    }
}
