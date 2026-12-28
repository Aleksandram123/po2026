package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class SilnikTest
{
    @Test
    public void uruchomIZatrzymaj()
    {
        Silnik s = new Silnik("V8", 200, 5000, 6000);
        assertEquals(0, s.getObroty());      // przed

        s.uruchom();
        assertEquals(800, s.getObroty());    // po

        s.zatrzymaj();
        assertEquals(0, s.getObroty());      // zatrzymanie
    }

    @Test
    public void obrotyNiePrzekraczajaMax()
    {
        Silnik s = new Silnik("V8", 200, 5000, 1000);
        s.uruchom();
        s.zwiekszObroty();
        assertEquals(900, s.getObroty());
        s.zwiekszObroty();
        s.zwiekszObroty();
        assertEquals(1000, s.getObroty());   // nie wiecej niz max
        s.zmniejszObroty();
        assertEquals(900, s.getObroty());
    }

    @Test
    public void obrotyNieSpadajaPonizejJalowych()
    {
        Silnik s = new Silnik("V8", 200, 5000, 6000);
        s.uruchom();
        s.zmniejszObroty();
        assertEquals(800, s.getObroty());    // nie mniej niz 800
    }

    @Test
    public void wylaczonySilnikNieZwiekszaObrotow()
    {
        Silnik s = new Silnik("V8", 200, 5000, 6000);
        s.zwiekszObroty();
        assertEquals(0, s.getObroty());
        assertEquals("V8", s.getNazwa());
        assertEquals(200, s.getWaga(), 0.0001);
    }
}