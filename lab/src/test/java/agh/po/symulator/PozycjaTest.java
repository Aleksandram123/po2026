package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class PozycjaTest
{
    @Test
    public void konstdom00()
    {
        Pozycja pozycja = new Pozycja();
        // assertEquals(OCZEKIWANE, FAKTYCZNE, TOLERANCJA)
        assertEquals(0.0, pozycja.getX(), 0.0001);
        assertEquals(0.0, pozycja.getY(), 0.0001);
    }

    @Test
    public void odlegloscDo()
    {
        Pozycja pozycja = new Pozycja(0, 0);
        assertEquals(5.0, pozycja.odlegloscDo(new Pozycja(3, 4)), 0.0001);
    }

    @Test
    public void przemiesc1krok()
    {
        Pozycja pozycja = new Pozycja(0, 0);
        boolean czywCelu = pozycja.przemiesc(0.1, 10, new Pozycja(3, 4));

        assertEquals(0.6, pozycja.getX(), 0.0001);
        assertEquals(0.8, pozycja.getY(), 0.0001);
        assertFalse(czywCelu);
    }

    @Test
    public void przemiescZInnegoStartu()
    {
        Pozycja pozycja = new Pozycja(0, 1);
        pozycja.przemiesc(0.1, 10, new Pozycja(3, 5));

        assertEquals(0.6, pozycja.getX(), 0.0001);
        assertEquals(1.8, pozycja.getY(), 0.0001);
    }

    @Test
    public void bezprzejechania()
    {
        Pozycja pozycja = new Pozycja(0, 0);
        boolean wCelu = pozycja.przemiesc(0.1, 100, new Pozycja(3, 4));

        assertEquals(3.0, pozycja.getX(), 0.0001);
        assertEquals(4.0, pozycja.getY(), 0.0001);
        assertTrue(wCelu);
    }

    @Test(expected = IllegalArgumentException.class)
    public void ujemnaVWyjatek()
    {
        Pozycja pozycja = new Pozycja(0, 0);
        pozycja.przemiesc(0.1, -10, new Pozycja(3, 4));
    }
}
