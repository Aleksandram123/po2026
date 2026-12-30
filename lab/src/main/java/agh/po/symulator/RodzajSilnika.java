package agh.po.symulator;


// enum = typ z ustalona lista wartosci (tu: BENZYNOWY i DIESEL)
public enum RodzajSilnika
{
    BENZYNOWY("Benzynowy 1.6", 120, 6000, 6500),
    DIESEL("Diesel 2.0 TDI", 165, 9500, 4500);

    private final String nazwa;
    private final int waga;
    private final double cena;
    private final int maxObroty;

    RodzajSilnika(String nazwa, int waga, double cena, int maxObroty)
    {
        this.nazwa = nazwa;
        this.waga = waga;
        this.cena = cena;
        this.maxObroty = maxObroty;
    }


    public Silnik utworz()
    {
        return new Silnik(nazwa, waga, cena, maxObroty);
    }

    // ten tekst widac w ComboBox (ladny tekst Diesel 2.0 TDI, a nie disel)
    @Override
    public String toString()
    {
        return nazwa;
    }
}
