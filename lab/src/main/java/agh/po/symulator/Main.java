package agh.po.symulator;

public class Main {
    public static void main(String[] args) {

        Silnik silnik = new Silnik("Toyota", "1.8 VVT-i", 120, 8000, 6500);
        Sprzeglo sprzeglo = new Sprzeglo("Valeo", "V200", 7, 600);
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Aisin", "M6", 40, 3000, 6, sprzeglo);
        Samochod auto = new Samochod("KR 1234A", "Toyota Corolla", 190, silnik, skrzynia, new Pozycja(0, 0));

        auto.wlacz();

        // 1. zmiana biegu bez sprzegla(wyjatek)
        try {
            skrzynia.zwiekszBieg();
        } catch (IllegalStateException e) {
            System.out.println("Wyjatek: " + e.getMessage());
        }

        // poprawna zmiana biegow i dodanie gazu
        try {
            sprzeglo.wcisnij();
            skrzynia.zwiekszBieg();
            skrzynia.zwiekszBieg();
            sprzeglo.zwolnij();
            silnik.zwiekszObroty(1000);
        } catch (IllegalStateException | IllegalArgumentException e) {
            System.out.println("Wyjatek: " + e.getMessage());
        }
        auto.wyswietlStan();

        // jazda do celu
        auto.jedzDo(new Pozycja(100, 50));

        // przekroczenie max obrotow(wyjatek)
        try {
            silnik.zwiekszObroty(10000);
        } catch (IllegalArgumentException e) {
            System.out.println("Wyjatek: " + e.getMessage());
        }

        // wrzucamy wsteczny: 2 -> 1 -> 0 (luz) -> -1 (wsteczny)(wyjatek)
        try {
            sprzeglo.wcisnij();
            skrzynia.zmniejszBieg();
            skrzynia.zmniejszBieg();
            skrzynia.zmniejszBieg();
            System.out.println("Wrzucono wsteczny, bieg: " + skrzynia.getAktBieg());
            skrzynia.zmniejszBieg();
        } catch (IllegalStateException | IllegalArgumentException e) {
            System.out.println("Wyjatek: " + e.getMessage());
        }
        sprzeglo.zwolnij();
        auto.wyswietlStan();

        // cofamy o 10 w lewo
        auto.jedzDo(new Pozycja(90, 50));

        auto.wylacz();
        auto.wyswietlStan();
    }
}
