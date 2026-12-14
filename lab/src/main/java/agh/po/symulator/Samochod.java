package agh.po.symulator;

public class Samochod {
    private static final double A = 0.01; // stala ze wzoru V = A * obroty * przelozenie

    private boolean stanWlaczenia;
    private String nrRejest;
    private String model;
    private double predkoscMax;

    private Silnik silnik;
    private SkrzyniaBiegow skrzynia;
    private Pozycja aktualnaPozycja;


    public Samochod() {
        this.nrRejest = "KR 12345";
        this.model = "Fiat 126p";
        this.predkoscMax = 120;
        this.silnik = new Silnik("Fiat", "126A1", 80, 1500, 5000);
        Sprzeglo sprzeglo = new Sprzeglo("Sachs", "S1", 5, 300);
        this.skrzynia = new SkrzyniaBiegow("Fiat", "4B", 30, 1000, 4, sprzeglo);
        this.aktualnaPozycja = new Pozycja();
        this.stanWlaczenia = false;
    }


    public Samochod(String nrRejest, String model, double predkoscMax,
                    Silnik silnik, SkrzyniaBiegow skrzynia, Pozycja pozycja) {
        this.nrRejest = nrRejest;
        this.model = model;
        this.predkoscMax = predkoscMax;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.aktualnaPozycja = pozycja;
        this.stanWlaczenia = false;
    }


    public void wlacz() {
        silnik.uruchom();
        stanWlaczenia = true;
    }


    public void wylacz() {
        silnik.zatrzymaj();
        skrzynia.zerujBieg();
        stanWlaczenia = false;
    }


    public void jedzDo(Pozycja cel) {
        if (!stanWlaczenia) {
            System.out.println("Samochod jest wylaczony, nie moze jechac!");
            return;
        }
        if (getAktPredkosc() == 0) {
            System.out.println("Samochod stoi - wrzuc bieg, zeby jechac!");
            return;
        }

        double dt = 0.1; // 100 ms
        int kroki = 0;
        while (aktualnaPozycja.getX() != cel.getX() || aktualnaPozycja.getY() != cel.getY()) {
            aktualnaPozycja.przemiesc(dt, getAktPredkosc(), cel);
            kroki++;
        }
        System.out.println("Samochod dojechal do " + aktualnaPozycja.getPozycja()
                + " w " + kroki + " krokach (" + String.format("%.1f", kroki * dt) + " s)");
    }


    public double getWaga() {
        return silnik.getWaga() + skrzynia.getWaga() + skrzynia.getSprzeglo().getWaga();
    }


    public double getAktPredkosc() {
        double v = A * silnik.getObroty() * skrzynia.getAktPrzelozenie();
        if (v > predkoscMax) {
            v = predkoscMax;
        }
        if (v < -predkoscMax) {
            v = -predkoscMax;
        }
        return v;
    }

    public Pozycja getAktPozycja() {
        return aktualnaPozycja;
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzynia() {
        return skrzynia;
    }

    public String getModel() {
        return model;
    }

    public String getNrRejest() {
        return nrRejest;
    }

    public boolean isStanWlaczenia() {
        return stanWlaczenia;
    }


    @Override
    public String toString() {
        return model + " (" + nrRejest + ")";
    }

    public void wyswietlStan() {
        String bieg;
        if (skrzynia.getAktBieg() == -1) {
            bieg = "R (wsteczny)";
        } else if (skrzynia.getAktBieg() == 0) {
            bieg = "N (luz)";
        } else {
            bieg = skrzynia.getAktBieg() + "/" + skrzynia.getIloscBiegow();
        }

        System.out.println("----- " + model + " (" + nrRejest + ") -----");
        System.out.println("Wlaczony: " + stanWlaczenia);
        System.out.println("Silnik: " + silnik.getProducent() + " " + silnik.getModel()
                + ", obroty: " + silnik.getObroty() + "/" + silnik.getMaxObroty());
        System.out.println("Bieg: " + bieg + ", przelozenie: " + skrzynia.getAktPrzelozenie());
        System.out.println("Sprzeglo wcisniete: " + skrzynia.getSprzeglo().isStanSprzegla());
        System.out.println("Predkosc: " + String.format("%.1f", getAktPredkosc()));
        System.out.println("Pozycja: " + aktualnaPozycja.getPozycja());
        System.out.println("Waga czesci: " + getWaga() + " kg");
    }
}