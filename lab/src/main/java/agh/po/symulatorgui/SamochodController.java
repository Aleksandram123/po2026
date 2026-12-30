package agh.po.symulatorgui;

import agh.po.symulator.Komponent;
import agh.po.symulator.Pozycja;
import agh.po.symulator.Samochod;
import agh.po.symulator.SamochodListener;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class SamochodController implements SamochodListener
{

    // lista WSZYSTKICH samochodow, pokazywana w ComboBox
    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();

    // AKTUALNIE WYBRANY samochod
    private Samochod samochod;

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
        // kilka gotowych samochodow
        samochody.add(new Samochod("KR 12345", "Fiat", 120,
                new Silnik("V8", 200, 5000, 6000),
                new SkrzyniaBiegow("ZF", 50, 3000, 5, new Sprzeglo("Sachs", 10, 800)),
                new Pozycja(0, 0)));
        samochody.add(new Samochod("KR 67890", "Audi", 240,
                new Silnik("TFSI", 150, 9000, 7000),
                new SkrzyniaBiegow("Aisin", 45, 4000, 6, new Sprzeglo("LuK", 8, 700)),
                new Pozycja(150, 100)));
        samochody.add(new Samochod("KR 11111", "Toyota", 190,
                new Silnik("VVT-i", 120, 7000, 6500),
                new SkrzyniaBiegow("Toyota", 40, 3500, 5, new Sprzeglo("Valeo", 7, 600)),
                new Pozycja(300, 50)));

        carComboBox.setItems(samochody);


        //do wykonania, gdy coś się stanie
        carComboBox.setOnAction(event ->
                ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()));


        //klikniecie na mapie, nowy cel jazdy
        mapaPane.setOnMouseClicked(event ->
        {
            if (samochod != null)
            {
                samochod.jedzDo(new Pozycja(event.getX(), event.getY()));
            }
        });


        //pierwsze auto jako aktywne
        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
    }


    // Wola ja SAMOCHOD po kazdej zmianie
    @Override
    public void update()
    {
        Platform.runLater(() -> refresh()); //jak bedziesz mogl
    }


    private void ustawAktywny(Samochod nowy)
    {
        if (samochod != null) samochod.removeListener(this);
        samochod = nowy;
        if (samochod != null) samochod.addListener(this);
        refresh();
    }


    public void dodajSamochod(Samochod nowy)
    {
        samochody.add(nowy);
        carComboBox.getSelectionModel().select(nowy);
        ustawAktywny(nowy);   // select() z kodu nie uruchamia setOnAction
    }


    public boolean czyNumerIstnieje(String nrRejest)
    {
        for (Samochod auto : samochody)
        {
            if (auto.getNrRejest().equalsIgnoreCase(nrRejest))
            {
                return true;
            }
        }
        return false;
    }


    // FXML samochod
    @FXML
    private void onWlaczButton()
    {
        samochod.wlacz();
    }

    @FXML
    private void onWylaczButton()
    {
        samochod.wylacz();
    }

    // FXML skrzynia
    @FXML
    private void onZwiekszBiegButton()
    {
        try
        {
            samochod.zwiekszBieg();
        }
        catch (Exception wyjatek)
        {
            pokazBlad(wyjatek.getMessage());
        }
    }

    @FXML
    private void onZmniejszBiegButton()
    {
        try
        {
            samochod.zmniejszBieg();
        }
        catch (Exception wyjatek)
        {
            pokazBlad(wyjatek.getMessage());
        }
    }

    // FXML silnik
    @FXML
    private void onDodajGazuButton()
    {
        samochod.zwiekszObroty();
    }

    @FXML
    private void onZmniejszGazButton()
    {
        samochod.zmniejszObroty();
    }

    // FXML sprzeglo
    @FXML
    private void onWcisnijButton()
    {
        samochod.wcisnijSprzeglo();
    }

    @FXML
    private void onZwolnijButton()
    {
        samochod.zwolnijSprzeglo();
    }


    @FXML
    private void onDodajNowyButton() throws IOException
    {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("dodaj-samochod-view.fxml"));
        //  nowe, puste okno
        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load())); // buduje zawartosc z FXML (i tworz DodajSamochodController)
        stage.setTitle("Dodaj nowy samochód");
        DodajSamochodController ctrl = loader.getController();
        ctrl.setMainController(this);   // nowe okno musi wiedziec, komu oddac samochod
        stage.show();
    }


    private void pokazBlad(String wiadomosc)
    {
        Alert alert = new Alert(Alert.AlertType.ERROR); //// okienko z czerwonym "X"
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    private void pokazKomponent(Komponent komponent, TextField nazwa, TextField cena, TextField waga)
    {
        nazwa.setText(komponent.getNazwa());
        cena.setText(String.valueOf(komponent.getCena()));
        waga.setText(String.valueOf(komponent.getWaga()));
    }

    private void refresh()
    {
        modelTextField.setText(samochod.getModel());
        nrRejestTextField.setText(samochod.getNrRejest());
        wagaTextField.setText(String.valueOf(samochod.getWaga()));
        predkoscTextField.setText(String.format("%.1f", samochod.getAktPredkosc()));
        stanTextField.setText(samochod.isWlaczony() ? "Włączony" : "Wyłączony");

        pokazKomponent(samochod.getSkrzynia(), skrzyniaNazwaTextField, skrzyniaCenaTextField, skrzyniaWagaTextField);
        biegTextField.setText(String.valueOf(samochod.getSkrzynia().getAktBieg()));

        pokazKomponent(samochod.getSilnik(), silnikNazwaTextField, silnikCenaTextField, silnikWagaTextField);
        obrotyTextField.setText(String.valueOf(samochod.getSilnik().getObroty()));

        pokazKomponent(samochod.getSkrzynia().getSprzeglo(), sprzegloNazwaTextField, sprzegloCenaTextField, sprzegloWagaTextField);
        sprzegloStanTextField.setText(samochod.getSkrzynia().getSprzeglo().isWcisniete() ? "Wciśnięte" : "Zwolnione");

        carImageView.setTranslateX(samochod.getAktPozycja().getX());
        carImageView.setTranslateY(samochod.getAktPozycja().getY());
    }
}
