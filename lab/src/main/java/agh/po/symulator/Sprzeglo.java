package agh.po.symulator;

public class Sprzeglo extends Komponent {
    private boolean stanSprzegla; // true = wcisniete

    public Sprzeglo(String producent, String model, double waga, double cena) {
        super("Sprzeglo", producent, model, waga, cena);
        this.stanSprzegla = false;
    }

    // ustawia sprzeglo na aktywne
    public void wcisnij() {
        stanSprzegla = true;
    }

    // ustawia sprzeglo na nieaktywne
    public void zwolnij() {
        stanSprzegla = false;
    }

    public boolean isStanSprzegla() {
        return stanSprzegla;
    }
}
