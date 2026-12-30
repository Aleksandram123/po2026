package agh.po.symulatorgui;

import agh.po.symulator.Pozycja;
import agh.po.symulator.RodzajSilnika;
import agh.po.symulator.Samochod;
import agh.po.symulator.Silnik;
import agh.po.symulator.SkrzyniaBiegow;
import agh.po.symulator.Sprzeglo;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class DodajSamochodController
{
    //POLA @FXML
    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField predkoscMaxTextField;
    @FXML private ComboBox<RodzajSilnika> engineComboBox;
    @FXML private ComboBox<Integer> biegiComboBox;
    @FXML private Button confirmButton;
    @FXML private Button cancelButton;


    // Referencja (odnosnik) do kontrolera GLOWNEGO okna
    private SamochodController mainController;

    // Bez tego to okno nie wiedzialoby, komu oddac samochod
    // Wola to GLOWNY kontroler zaraz po otwarciu tego okna
    public void setMainController(SamochodController mainController)
    {
        this.mainController = mainController;
    }

    @FXML
    public void initialize()
    {
        engineComboBox.getItems().addAll(RodzajSilnika.values());
        engineComboBox.getSelectionModel().selectFirst();

        biegiComboBox.getItems().addAll(4, 5, 6);
        biegiComboBox.getSelectionModel().select(Integer.valueOf(5));
    }

    @FXML
    private void onConfirmButton()
    {

        String model = modelTextField.getText().trim();
        String nrRejest = registrationTextField.getText().trim();


        if (model.isEmpty())
        {
            pokazBlad("Podaj model");
            return;
        }
        if (nrRejest.isEmpty())
        {
            pokazBlad("Podaj numer rejestracyjny");
            return;
        }

        if (mainController.czyNumerIstnieje(nrRejest))
        {
            pokazBlad("Samochód o numerze " + nrRejest + " już jest na liście");
            return;
        }

        double predkoscMax;
        try
        {
            predkoscMax = Double.parseDouble(predkoscMaxTextField.getText().trim());
        }
        catch (NumberFormatException wyjatek)
        {
            pokazBlad("Prędkość maksymalna musi być liczbą");
            return;
        }
        if (predkoscMax <= 0)
        {
            pokazBlad("Prędkość maksymalna musi być większa od 0");
            return;
        }


        Silnik silnik = engineComboBox.getValue().utworz();   // nowy silnik z wybranego rodzaju
        int biegi = biegiComboBox.getValue();
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Skrzynia " + biegi + "-biegowa", 40, 3000, biegi,
                new Sprzeglo("Sprzęgło standard", 8, 600));
        Samochod nowy = new Samochod(nrRejest, model, predkoscMax, silnik, skrzynia, new Pozycja(0, 0));

        //dopisuje go do listy w ComboBox
        mainController.dodajSamochod(nowy);
        zamknij();
    }

    //anuluj
    @FXML
    private void onCancelButton()
    {
        zamknij();
    }

    private void zamknij()
    {

        Stage stage = (Stage) confirmButton.getScene().getWindow();
        stage.close();
    }

    private void pokazBlad(String wiadomosc)
    {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Błąd");
        alert.setHeaderText(null);
        alert.setContentText(wiadomosc);
        alert.showAndWait();
    }
}
