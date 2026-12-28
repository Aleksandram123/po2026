package agh.po.symulator;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Samochod extends Thread
{
    private static final double A = 0.01;   // V = A * obroty * przelozenie
    public static final double DT = 0.1;

    private boolean stanWlaczenia;
    private final String nrRejest;
    private final String model;
    private final double predkoscMax;
    private final Silnik silnik;
    private final SkrzyniaBiegow skrzynia;
    private final Pozycja aktualnaPozycja;


    private volatile Pozycja cel;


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

        setDaemon(true);
        start();
    }

    public Samochod(String nrRejest, String model, double predkoscMax, Silnik silnik, SkrzyniaBiegow skrzynia)
    {
        this(nrRejest, model, predkoscMax, silnik, skrzynia, new Pozycja());
    }


    public void addListener(SamochodListener l) { listeners.add(l); }
    public void removeListener(SamochodListener l) { listeners.remove(l); }

    private void notifyListeners()
    {
        for (SamochodListener l : listeners)
        {
            l.update();
        }
    }


    @Override
    public void run()
    {
        while (true)
        {
            Pozycja docelowa = cel;
            if (docelowa != null && !aktualnaPozycja.rowna(docelowa))
            {
                aktualnaPozycja.przemiesc(DT, Math.abs(getAktPredkosc()), docelowa);
                notifyListeners();
            }
            try
            {
                Thread.sleep(100);    // 100 ms przerwy = jeden krok co 0.1 s
            }
            catch (InterruptedException e)
            {
                return;               // ktos przerwal watek -> konczymy
            }
        }
    }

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
        try
        {
            while (skrzynia.getAktBieg() > SkrzyniaBiegow.luz)
            {
                skrzynia.zmniejszBieg();
            }
            while (skrzynia.getAktBieg() < SkrzyniaBiegow.luz)
            {
                skrzynia.zwiekszBieg();
            }
        }
        catch (Exception e)
        {
            System.out.println("Blad: " + e.getMessage());
        }
        sprzegloAuta.zwolnij();

        silnik.zatrzymaj();
        stanWlaczenia = false;
        notifyListeners();
    }


    public void zwiekszBieg() throws Exception
    {
        skrzynia.zwiekszBieg();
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
        double v = A * silnik.getObroty() * skrzynia.getAktPrzelozenie();
        return Math.max(-predkoscMax, Math.min(v, predkoscMax));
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

    @Override
    public String toString()
    {
        return model + " [" + nrRejest + "]";
    }
}
