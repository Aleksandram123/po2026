package agh.po.symulator;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

//po utworzeniu odpala w tle pętlę jazdy i przez listenerów daje znać oknu co się dzieje
public class Samochod extends Thread
{
    //WIELKIMI LITERAMI niezmienna wartosc dla wszystkich aut
    private static final double STALA_A = 0.01;   // V = A * obroty * przelozenie
    public static final double DT = 0.1;

    private boolean stanWlaczenia;
    private final String nrRejest;
    private final String model;
    private final double predkoscMax;
    private final Silnik silnik;
    private final SkrzyniaBiegow skrzynia;
    private final Pozycja aktualnaPozycja;

    //pole trzymające punkt, do którego ma jechać auto
    private volatile Pozycja cel;

    //lista obserwatorow
    private final List<SamochodListener> listeners = new CopyOnWriteArrayList<>();


    public Samochod(String nrRejest, String model, double predkoscMax, Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja startowa)
    {
        if (silnik == null || skrzynia == null || startowa == null)
        {
            throw new IllegalArgumentException("Samochod potrzebuje silnika, skrzyni i pozycji startowej");
        }
        this.nrRejest = nrRejest;
        this.model = model;
        this.predkoscMax = predkoscMax;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.aktualnaPozycja = startowa;
        this.stanWlaczenia = false;


        setDaemon(true); //jak zamkniesz okno, nie blokuj wyjścia z programu
        start(); //uruchamia NOWY watek, a Java sama wola w nim run()
    }

    public Samochod(String nrRejest, String model, double predkoscMax, Silnik silnik, SkrzyniaBiegow skrzynia)
    {
        this(nrRejest, model, predkoscMax, silnik, skrzynia, new Pozycja());
    }


    public void addListener(SamochodListener listener) { listeners.add(listener); }
    public void removeListener(SamochodListener listener) { listeners.remove(listener); }


    private void notifyListeners()
    {
        for (SamochodListener listener : listeners)
        {
            listener.update();
        }
    }


    //Jazda do celu
    //@Override nadpisuje pusta metode run() z klasy Thread
    @Override
    public void run()
    {
        while (true)
        {
            Pozycja docelowa = cel;   // kopia, bo cel moze sie zmienic w trakcie (klikniecie)
            if (docelowa != null && !aktualnaPozycja.rowna(docelowa))
            {
                aktualnaPozycja.przemiesc(DT, Math.abs(getAktPredkosc()), docelowa);
                notifyListeners();
            }
            try
            {
                Thread.sleep(100);    // 100 ms przerwy = jeden krok co 0.1 s
            }
            catch (InterruptedException wyjatek)
            {
                return;
            }
        }
    }

    //ustawia nowy cel(tylko zapis, wola to klik na mapie w kontrolerze)
    public void jedzDo(Pozycja nowyCel)
    {
        this.cel = nowyCel;
    }


    public void wlacz()
    {
        silnik.uruchom();
        stanWlaczenia = true;
        notifyListeners();
    }

    public void wylacz()
    {
        Sprzeglo sprzegloAuta = skrzynia.getSprzeglo();
        sprzegloAuta.wcisnij();

        //wymagany, bo zmniejszBieg()/zwiekszBieg() maja "throws Exception"
        try
        {
            while (skrzynia.getAktBieg() > SkrzyniaBiegow.LUZ)   // z biegu do przodu -> w dol do luzu
            {
                skrzynia.zmniejszBieg();
            }
            while (skrzynia.getAktBieg() < SkrzyniaBiegow.LUZ)   // ze wstecznego -> w gore do luzu
            {
                skrzynia.zwiekszBieg();
            }
        }
        catch (Exception wyjatek)
        {
            System.out.println("Blad: " + wyjatek.getMessage());
        }
        sprzegloAuta.zwolnij();

        silnik.zatrzymaj();
        stanWlaczenia = false;
        notifyListeners();
    }


    //POWIADAMIA samochod
    public void zwiekszBieg() throws Exception
    {
        skrzynia.zwiekszBieg();   // gdy brak sprzegla -> wyjatek leci dalej do kontrolera
        notifyListeners();
    }

    public void zmniejszBieg() throws Exception
    {
        skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void zwiekszObroty()
    {
        silnik.zwiekszObroty();
        notifyListeners();
    }

    public void zmniejszObroty()
    {
        silnik.zmniejszObroty();
        notifyListeners();
    }

    public void wcisnijSprzeglo()
    {
        skrzynia.getSprzeglo().wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo()
    {
        skrzynia.getSprzeglo().zwolnij();
        notifyListeners();
    }


    public double getAktPredkosc()
    {

        if (!stanWlaczenia || skrzynia.getSprzeglo().isWcisniete())
        {
            return 0.0;
        }
        double predkosc = STALA_A * silnik.getObroty() * skrzynia.getAktPrzelozenie();
        return Math.max(-predkoscMax, Math.min(predkosc, predkoscMax));
    }

    public double getWaga()
    {
        return silnik.getWaga() + skrzynia.getWaga() + skrzynia.getSprzeglo().getWaga();
    }


    public Pozycja getAktPozycja() { return aktualnaPozycja; }

    public boolean isWlaczony() { return stanWlaczenia; }
    public String getNrRejest() { return nrRejest; }
    public String getModel() { return model; }
    public double getPredkoscMax() { return predkoscMax; }
    public Silnik getSilnik() { return silnik; }
    public SkrzyniaBiegow getSkrzynia() { return skrzynia; }

    //tekst widoczny w ComboBox
    @Override
    public String toString()
    {
        return model + " [" + nrRejest + "]";
    }
}
