package agh.po.symulator;

public class Main
{
    public static void main(String[] args) throws Exception
    {

        Pozycja pozycja = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(3, 4);
        boolean dojechal = false;
        while (!dojechal)
        {
            dojechal = pozycja.przemiesc(0.1, 10, cel);
            System.out.printf("Pozycja: (%.1f, %.1f)%n", pozycja.getX(), pozycja.getY());
        }

        // TEST SILNIKA
        Silnik silnik = new Silnik("V8", 200, 5000, 6000);
        silnik.uruchom();
        silnik.zwiekszObroty();
        System.out.println("Obroty: " + silnik.getObroty());

        // SPRZEGLO + SKRZYNIA
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", 10, 800);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("ZF", 50, 3000, 5, sprzeglo);

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        sprzeglo.zwolnij();
        System.out.println("Bieg: " + skrzynia.getAktBieg());

        // WYJATEK - zmiana biegu bez sprzegla
        try
        {
            skrzynia.zwiekszBieg();
        }
        catch (Exception wyjatek)
        {
            System.out.println("Wyjatek: " + wyjatek.getMessage());
        }

        // TEST BEZ GUI, auto jedzie do (100, 0), wypisujemy pozycje przez 2 sekundy
        Silnik silnikAuta = new Silnik("V8", 200, 5000, 6000);
        Sprzeglo sprzegloAuta = new Sprzeglo("Sachs", 10, 800);
        SkrzyniaBiegow skrzyniaAuta = new SkrzyniaBiegow("ZF", 50, 3000, 5, sprzegloAuta);
        Samochod auto = new Samochod("KR 12345", "Fiat", 120, silnikAuta, skrzyniaAuta, new Pozycja(0, 0));

        auto.wlacz();
        auto.wcisnijSprzeglo();
        auto.zwiekszBieg();
        auto.zwiekszBieg();
        auto.zwolnijSprzeglo();
        for (int licznik = 0; licznik < 12; licznik++)
        {
            auto.zwiekszObroty();
        }
        System.out.println("Auto: " + auto + ", predkosc: " + auto.getAktPredkosc());

        auto.jedzDo(new Pozycja(100, 0));
        for (int krok = 0; krok < 20; krok++)    // 20 * 100 ms = 2 sekundy
        {
            Thread.sleep(100);
            System.out.println("Pozycja auta: " + auto.getAktPozycja());
        }
    }
}
