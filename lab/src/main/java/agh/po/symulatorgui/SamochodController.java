package agh.po.symulatorgui;

import agh.po.symulator.Komponent;
import agh.po.symulator.Pozycja;
import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

public class SamochodController
{

    private Samochod samochod = new Samochod("KR 12345", "Fiat", 120,
            new Silnik("Fiat", "V8", 200, 5000, 6000),
            new SkrzyniaBiegow("ZF", "5B", 50, 3000, 5,
                    new Sprzeglo("Sachs", "S1", 10, 800)),
            new Pozycja(0, 0));

    @FXML private TextField modelTextField;
    @FXML private TextField nrRejestTextField;
    @FXML private TextField wagaTextField;
    @FXML private TextField predkoscTextField;
    @FXML private TextField stanTextField;
    @FXML private Button wlaczButton;
    @FXML private Button wylaczButton;

    @FXML private TextField skrzyniaNazwaTextField;
    @FXML private TextField skrzyniaCenaTextField;
    @FXML private TextField skrzyniaWagaTextField;
    @FXML private TextField biegTextField;
    @FXML private Button zwiekszBiegButton;
    @FXML private Button zmniejszBiegButton;

    @FXML private TextField silnikNazwaTextField;
    @FXML private TextField silnikCenaTextField;
    @FXML private TextField silnikWagaTextField;
    @FXML private TextField obrotyTextField;
    @FXML private Button dodajGazuButton;
    @FXML private Button zmniejszGazButton;

    @FXML private TextField sprzegloNazwaTextField;
    @FXML private TextField sprzegloCenaTextField;
    @FXML private TextField sprzegloWagaTextField;
    @FXML private TextField sprzegloStanTextField;
    @FXML private Button wcisnijButton;
    @FXML private Button zwolnijButton;

    @FXML private ComboBox<Samochod> carComboBox;
    @FXML private Button dodajNowyButton;
    @FXML private Button usunButton;
    @FXML private Pane mapaPane;
    @FXML private ImageView carImageView;

    @FXML
    public void initialize()
    {
        refresh();
    }

    @FXML
    private void onWlaczButton()
    {
        System.out.println("wlacz");
        samochod.wlacz();
        refresh();
    }

    @FXML
    private void onWylaczButton()
    {
        System.out.println("wylacz");
        samochod.wylacz();
        refresh();
    }

    @FXML
    private void onZwiekszBiegButton()
    {
        System.out.println("zwieksz bieg");
        try
        {
            samochod.getSkrzynia().zwiekszBieg();
        }
        catch (Exception e)
        {
            System.out.println("Blad: " + e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onZmniejszBiegButton()
    {
        System.out.println("zmniejsz bieg");
        try
        {
            samochod.getSkrzynia().zmniejszBieg();
        }
        catch (Exception e)
        {
            System.out.println("Blad: " + e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onDodajGazuButton()
    {
        System.out.println("dodaj gazu");
        try
        {
            samochod.getSilnik().zwiekszObroty(500);
        }
        catch (Exception e)
        {
            System.out.println("Blad: " + e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onZmniejszGazButton()
    {
        System.out.println("zmniejsz gaz");
        try
        {
            samochod.getSilnik().zmniejszObroty(500);
        }
        catch (Exception e)
        {
            System.out.println("Blad: " + e.getMessage());
        }
        refresh();
    }

    @FXML
    private void onWcisnijButton()
    {
        System.out.println("wcisnij sprzeglo");
        samochod.getSkrzynia().getSprzeglo().wcisnij();
        refresh();
    }

    @FXML
    private void onZwolnijButton()
    {
        System.out.println("zwolnij sprzeglo");
        samochod.getSkrzynia().getSprzeglo().zwolnij();
        refresh();
    }

    private void refresh()
    {
        modelTextField.setText(samochod.getModel());
        nrRejestTextField.setText(samochod.getNrRejest());
        wagaTextField.setText(samochod.getWaga() + " kg");
        predkoscTextField.setText(String.format("%.1f", samochod.getAktPredkosc()));
        if (samochod.isStanWlaczenia())
        {
            stanTextField.setText("włączony");
        }
        else
        {
            stanTextField.setText("wyłączony");
        }

        SkrzyniaBiegow skrzynia = samochod.getSkrzynia();
        pokazKomponent(skrzynia, skrzyniaNazwaTextField, skrzyniaCenaTextField, skrzyniaWagaTextField);
        biegTextField.setText(String.valueOf(skrzynia.getAktBieg()));

        Silnik silnik = samochod.getSilnik();
        pokazKomponent(silnik, silnikNazwaTextField, silnikCenaTextField, silnikWagaTextField);
        obrotyTextField.setText(String.valueOf(silnik.getObroty()));

        Sprzeglo sprzeglo = skrzynia.getSprzeglo();
        pokazKomponent(sprzeglo, sprzegloNazwaTextField, sprzegloCenaTextField, sprzegloWagaTextField);
        if (sprzeglo.isStanSprzegla())
        {
            sprzegloStanTextField.setText("wciśnięte");
        }
        else
        {
            sprzegloStanTextField.setText("zwolnione");
        }

        carImageView.setTranslateX(samochod.getAktPozycja().getX());
        carImageView.setTranslateY(samochod.getAktPozycja().getY());
    }

    private void pokazKomponent(Komponent k, TextField nazwa, TextField cena, TextField waga)
    {
        nazwa.setText(k.getProducent() + " " + k.getModel());
        cena.setText(k.getCena() + " zł");
        waga.setText(k.getWaga() + " kg");
    }
}