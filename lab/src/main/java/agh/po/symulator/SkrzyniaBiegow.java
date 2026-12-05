package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent {
    private int aktualnyBieg;   // -1 = wsteczny, 0 = luz, 1..iloscBiegow = biegi do przodu
    private int iloscBiegow;
    private double aktualnePrzelozenie;
    private Sprzeglo sprzeglo;

    public SkrzyniaBiegow(String producent, String model, double waga, double cena,
                          int iloscBiegow, Sprzeglo sprzeglo) {
        super("Skrzynia biegow", producent, model, waga, cena);
        this.iloscBiegow = iloscBiegow;
        this.sprzeglo = sprzeglo;
        this.aktualnyBieg = 0;
        this.aktualnePrzelozenie = 0;
    }

    public void zwiekszBieg() {
        if (!sprzeglo.isStanSprzegla()) {
            throw new IllegalStateException("Nie mozna zmienic biegu bez wcisnietego sprzegla!");
        }
        if (aktualnyBieg == iloscBiegow) {
            throw new IllegalArgumentException("To juz najwyzszy bieg!");
        }
        aktualnyBieg++;
        aktualnePrzelozenie = aktualnyBieg * 0.5;
    }

    public void zmniejszBieg() {
        if (!sprzeglo.isStanSprzegla()) {
            throw new IllegalStateException("Nie mozna zmienic biegu bez wcisnietego sprzegla!");
        }
        if (aktualnyBieg == -1) {
            throw new IllegalArgumentException("Jestes juz na wstecznym, nizej sie nie da!");
        }
        aktualnyBieg--;
        aktualnePrzelozenie = aktualnyBieg * 0.5; // dla wstecznego wychodzi ujemne
    }

    // ustawia luz (uzywane przy wylaczaniu samochodu)
    public void zerujBieg() {
        aktualnyBieg = 0;
        aktualnePrzelozenie = 0;
    }

    public int getAktBieg() {
        return aktualnyBieg;
    }

    public double getAktPrzelozenie() {
        return aktualnePrzelozenie;
    }

    public int getIloscBiegow() {
        return iloscBiegow;
    }

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }
}
