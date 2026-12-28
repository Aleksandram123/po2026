package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class SkrzyniaBiegowTest
{
    @Test(expected = Exception.class)
    public void zmianaBieguBezSprzeglaRzucaWyjatek() throws Exception
    {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", 10, 800);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", 50, 3000, 5, sprzeglo);
        skrzynia.zwiekszBieg();              // sprzeglo nie wcisniete
    }

    @Test
    public void bezSprzeglaBiegSieNieZmienia()
    {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", 10, 800);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", 50, 3000, 5, sprzeglo);
        try
        {
            skrzynia.zwiekszBieg();
        }
        catch (Exception wyjatek)
        {
            // spodziewany wyjatek
        }
        assertEquals(0, skrzynia.getAktBieg());  // bieg zostal na luzie
    }

    @Test
    public void zmianaBieguZeSprzeglem() throws Exception
    {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", 10, 800);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", 50, 3000, 5, sprzeglo);
        assertEquals(0, skrzynia.getAktBieg());

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        assertEquals(2, skrzynia.getAktBieg());
        assertEquals(1.0, skrzynia.getAktPrzelozenie(), 0.0001);

        skrzynia.zmniejszBieg();
        assertEquals(1, skrzynia.getAktBieg());
    }

    @Test
    public void biegNieWychodziPozaZakres() throws Exception
    {
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", 10, 800);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", 50, 3000, 3, sprzeglo);
        sprzeglo.wcisnij();

        for (int licznik = 0; licznik < 10; licznik++) skrzynia.zwiekszBieg();
        assertEquals(3, skrzynia.getAktBieg());                 // max = iloscBiegow

        for (int licznik = 0; licznik < 10; licznik++) skrzynia.zmniejszBieg();
        assertEquals(-1, skrzynia.getAktBieg());                // min = wsteczny
        assertTrue(skrzynia.isWsteczny());
    }
}
