package agh.po.symulator;

public class Silnik extends Komponent {
    private int maxObroty;
    private int obroty;

    public Silnik(String producent, String model, double waga, double cena, int maxObroty) {
        super("Silnik", producent, model, waga, cena);
        this.maxObroty = maxObroty;
        this.obroty = 0;
    }

    // ustawia obroty na wartosc poczatkowa
    public void uruchom() {
        obroty = 800;
        System.out.println("Silnik uruchomiony, obroty: " + obroty);
    }

    // zeruje obroty
    public void zatrzymaj() {
        obroty = 0;
        System.out.println("Silnik zatrzymany");
    }

    // kontrola obrotow(musza byc w zakresie 0 ... maxObroty)
    public void ustawObroty(int noweObroty) {
        if (obroty == 0 && noweObroty > 0) {
            throw new IllegalStateException("Silnik jest wylaczony! Najpierw go uruchom.");
        }
        if (noweObroty < 0) {
            throw new IllegalArgumentException("Obroty nie moga byc mniejsze od 0!");
        }
        if (noweObroty > maxObroty) {
            throw new IllegalArgumentException("Przekroczono max obroty (" + maxObroty + ")!");
        }
        obroty = noweObroty;
    }

    public void zwiekszObroty(int oIle) {
        ustawObroty(obroty + oIle);
    }

    public void zmniejszObroty(int oIle) {
        ustawObroty(obroty - oIle);
    }

    public int getObroty() {
        return obroty;
    }

    public int getMaxObroty() {
        return maxObroty;
    }
}
