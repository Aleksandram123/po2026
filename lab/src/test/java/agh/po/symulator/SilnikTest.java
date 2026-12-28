package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class SilnikTest
{
    @Test
    public void uruchomIZatrzymaj()
    {
        Silnik silnik = new Silnik("V8", 200, 5000, 6000);
        assertEquals(0, silnik.getObroty());      // przed

        silnik.uruchom();
        assertEquals(800, silnik.getObroty());    // po

        silnik.zatrzymaj();
        assertEquals(0, silnik.getObroty());      // zatrzymanie
    }

    @Test
    public void obrotyNiePrzekraczajaMax()
    {
        Silnik silnik = new Silnik("V8", 200, 5000, 1000);
        silnik.uruchom();
        silnik.zwiekszObroty();
        assertEquals(900, silnik.getObroty());
        silnik.zwiekszObroty();
        silnik.zwiekszObroty();
        assertEquals(1000, silnik.getObroty());   // nie wiecej niz max
        silnik.zmniejszObroty();
        assertEquals(900, silnik.getObroty());
    }

    @Test
    public void obrotyNieSpadajaPonizejJalowych()
    {
        Silnik silnik = new Silnik("V8", 200, 5000, 6000);
        silnik.uruchom();
        silnik.zmniejszObroty();
        assertEquals(800, silnik.getObroty());    // nie mniej niz 800
    }

    @Test
    public void wylaczonySilnikNieZwiekszaObrotow()
    {
        Silnik silnik = new Silnik("V8", 200, 5000, 6000);
        silnik.zwiekszObroty();
        assertEquals(0, silnik.getObroty());
        assertEquals("V8", silnik.getNazwa());
        assertEquals(200, silnik.getWaga(), 0.0001);
    }
}
