package agh.po.symulator;


public class Pozycja {
    private double x;
    private double y;


    public Pozycja() {
        this.x = 0;
        this.y = 0;
    }

    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Przesuwa pozycje o jeden krok w linii prostej w strone celu.
    // dt(czas kroku w sekundach)
    public void przemiesc(double dt, double v, Pozycja cel) {
        double dx = cel.x - x;
        double dy = cel.y - y;
        double odleglosc = Math.sqrt(dx * dx + dy * dy);
        double droga = Math.abs(v) * dt;

        if (droga >= odleglosc) {

            x = cel.x;
            y = cel.y;
        } else {
            x = x + dx / odleglosc * droga;
            y = y + dy / odleglosc * droga;
        }
    }

    public void aktualizujPozycje(double deltaX, double deltaY) {
        x = x + deltaX;
        y = y + deltaY;
    }

    public String getPozycja() {
        return "(" + String.format("%.2f", x) + ", " + String.format("%.2f", y) + ")";
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}