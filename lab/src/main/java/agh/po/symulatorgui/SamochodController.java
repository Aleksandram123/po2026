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
    // lista wszystkich samochodow (do ComboBox)
    private ObservableList<Samochod> samochody = FXCollections.observableArrayList();
    // aktualnie wybrany samochod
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

        // wybor auta z listy, wypisz sie ze starego, zapisz do nowego
        carComboBox.setOnAction(event ->
                ustawAktywny(carComboBox.getSelectionModel().getSelectedItem()));

        // klikniecie na mapie, punkt klikniecia to nowy cel jazdy
        mapaPane.setOnMouseClicked(event ->
        {
            if (samochod != null)
            {
                samochod.jedzDo(new Pozycja(event.getX(), event.getY()));
            }
        });

        // selectFirst() z kodu nie uruchamia setOnAction, wiec ustawAktywny wolamy sami
        carComboBox.getSelectionModel().selectFirst();
        ustawAktywny(carComboBox.getSelectionModel().getSelectedItem());
    }

    // OBSERWATOR
    // samochod wola update() po kazdej zmianie, takze z WLASNEGO watku (gdy jedzie),
    // a okno wolno zmieniac tylko z watku JavaFX -> Platform.runLater
    @Override
    public void update()
    {
        Platform.runLater(() -> refresh());
    }

    // zmiana aktywnego samochodu: wypisujemy sie ze starego, zapisujemy do nowego
    private void ustawAktywny(Samochod nowy)
    {
        if (samochod != null) samochod.removeListener(this);
        samochod = nowy;
        if (samochod != null) samochod.addListener(this);
        refresh();
    }

    // wola to okno dodawania samochodu po zatwierdzeniu formularza
    public void dodajSamochod(Samochod nowy)
    {
        samochody.add(nowy);
        carComboBox.getSelectionModel().select(nowy);
        ustawAktywny(nowy);   // select() z kodu nie uruchamia setOnAction
    }

    // sprawdzenie dla okna dodawania czy taki numer rejestracyjny juz jest na liscie
    public boolean czyNumerIstnieje(String nrRejest)
    {
        for (Samochod s : samochody)
        {
            if (s.getNrRejest().equalsIgnoreCase(nrRejest))
            {
                return true;
            }
        }
        return false;
    }

    // PRZYCISKI
    // refresh() nie jest juz potrzebne, samochod sam powiadamia okno (obserwator)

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
        catch (Exception e)
        {
            pokazBlad(e.getMessage());
        }
    }

    @FXML
    private void onZmniejszBiegButton()
    {
        try
        {
            samochod.zmniejszBieg();
        }
        catch (Exception e)
        {
            pokazBlad(e.getMessage());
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

    // przycisk "Dodaj nowy" -> otwiera drugie okno z formularzem
    @FXML
    private void onDodajNowyButton() throws IOException
    {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("dodaj-samochod-view.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle("Dodaj nowy samochód");
        DodajSamochodController ctrl = loader.getController();
        ctrl.setMainController(this);   // nowe okno musi wiedziec, komu oddac samochod
        stage.show();
    }

    //  POMOCNICZE
    private void pokazBlad(String wiadomosc)
    {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }

    private void pokazKomponent(Komponent k, TextField nazwa, TextField cena, TextField waga)
    {
        nazwa.setText(k.getNazwa());
        cena.setText(String.valueOf(k.getCena()));
        waga.setText(String.valueOf(k.getWaga()));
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
