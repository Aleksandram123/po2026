package agh.po.symulator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PozycjaTest {

    private static final double DELTA = 0.0001;

    @Test
    void ruchWzdluzOsiX() {
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(10, 0);

        p.przemiesc(0.1, 10, cel);

        assertEquals(1.0, p.getX(), DELTA);
        assertEquals(0.0, p.getY(), DELTA);
    }

    @Test
    void ruchWzdluzOsiY() {
        Pozycja p = new Pozycja(5, 5);
        Pozycja cel = new Pozycja(5, 20);

        p.przemiesc(0.1, 20, cel);

        assertEquals(5.0, p.getX(), DELTA);
        assertEquals(7.0, p.getY(), DELTA);
    }

    @Test
    void ruchPoSkosie() {
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(30, 40);

        p.przemiesc(0.1, 50, cel);

        assertEquals(3.0, p.getX(), DELTA);
        assertEquals(4.0, p.getY(), DELTA);
    }

    @Test
    void ruchWLewoIWGore() {
        Pozycja p = new Pozycja(10, 10);
        Pozycja cel = new Pozycja(4, 2);

        p.przemiesc(0.1, 20, cel);

        assertEquals(8.8, p.getX(), DELTA);
        assertEquals(8.4, p.getY(), DELTA);
    }

    @Test
    void niePrzeskakujeCelu() {
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(1, 1);

        p.przemiesc(0.1, 100, cel);

        assertEquals(1.0, p.getX(), DELTA);
        assertEquals(1.0, p.getY(), DELTA);
    }

    @Test
    void zerowaPredkosc() {
        Pozycja p = new Pozycja(3, 3);
        Pozycja cel = new Pozycja(10, 10);

        p.przemiesc(0.1, 0, cel);

        assertEquals(3.0, p.getX(), DELTA);
        assertEquals(3.0, p.getY(), DELTA);
    }

    @Test
    void jestJuzWCelu() {
        Pozycja p = new Pozycja(2, 3);
        Pozycja cel = new Pozycja(2, 3);

        p.przemiesc(0.1, 10, cel);

        assertEquals(2.0, p.getX(), DELTA);
        assertEquals(3.0, p.getY(), DELTA);
    }

    @Test
    void ujemnaPredkoscNaWstecznym() {
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(10, 0);

        p.przemiesc(0.1, -10, cel);

        assertEquals(1.0, p.getX(), DELTA);
        assertEquals(0.0, p.getY(), DELTA);
    }

    @Test
    void kilkaKrokowDoCelu() {
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(3, 4);


        for (int i = 0; i < 4; i++) {
            p.przemiesc(0.1, 10, cel);
        }
        assertEquals(2.4, p.getX(), DELTA);
        assertEquals(3.2, p.getY(), DELTA);

        p.przemiesc(0.1, 10, cel);
        assertEquals(3.0, p.getX(), DELTA);
        assertEquals(4.0, p.getY(), DELTA);
    }
}
