package agh.po.symulator;

public class Silnik extends Komponent
{
    private int maxObroty;
    private int obroty;

    public Silnik(String nazwa, double waga, double cena, int maxObroty)
    {
        super(nazwa, waga, cena); // dziedziczone z komponentu
        this.maxObroty = maxObroty;
        this.obroty = 0;
    }

    public void uruchom()
    {
        obroty = 800;
    }

    public void zatrzymaj()
    {
        obroty = 0;
    }

    public void zwiekszObroty() // +100
    {
        if (obroty > 0)
        {
            obroty = Math.min(obroty + 100, maxObroty);
        }
    }

    public void zmniejszObroty() // -100, ale nie ponizej 800 (jalowe)
    {
        if (obroty > 800)
        {
            obroty = Math.max(obroty - 100, 800);
        }
    }

    public int getObroty() { return obroty; }
    public int getMaxObroty() { return maxObroty; }
}