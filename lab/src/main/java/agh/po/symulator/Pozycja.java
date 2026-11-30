package agh.po.symulator;

public class Pozycja {
    private double x;
    private double y;


    public Pozycja(double x, double y) {
        this.x = x;
        this.y = y;
    }


    public void aktualizujPozycję(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }



    public void przemiesc(double dt, double v, Pozycja cel) {
        double dx = cel.x - this.x;
        double dy = cel.y - this.y;
        double odleglosc = Math.sqrt(dx * dx + dy * dy);
        double krok = v * dt;

        if (odleglosc <= krok) {
            this.x = cel.x;
            this.y = cel.y;
        } else {

            this.x += dx / odleglosc * krok;
            this.y += dy / odleglosc * krok;
        }
    }


    public String getPozycja() {
        return "X: " + x + ", Y: " + y;
    }
}