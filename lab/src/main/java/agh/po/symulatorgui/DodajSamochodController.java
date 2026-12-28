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
    @FXML private TextField modelTextField;
    @FXML private TextField registrationTextField;
    @FXML private TextField predkoscMaxTextField;
    @FXML private ComboBox<RodzajSilnika> engineComboBox;
    @FXML private ComboBox<Integer> biegiComboBox;
    @FXML private Button confirmButton;
    @FXML private Button cancelButton;

    // glowny kontroler, jemu oddajemy nowy samochod
    private SamochodController mainController;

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
        // trim()
        String model = modelTextField.getText().trim();
        String nrRejest = registrationTextField.getText().trim();

        // walidacja: puste pola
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
        //  walidacja: numer juz istnieje
        if (mainController.czyNumerIstnieje(nrRejest))
        {
            pokazBlad("Samochód o numerze " + nrRejest + " już jest na liście");
            return;
        }
        //  walidacja: liczba (litery zamiast liczby -> NumberFormatException)
        double predkoscMax;
        try
        {
            predkoscMax = Double.parseDouble(predkoscMaxTextField.getText().trim());
        }
        catch (NumberFormatException e)
        {
            pokazBlad("Prędkość maksymalna musi być liczbą");
            return;
        }
        if (predkoscMax <= 0)
        {
            pokazBlad("Prędkość maksymalna musi być większa od 0");
            return;
        }

        // skladamy samochod
        Silnik silnik = engineComboBox.getValue().utworz();
        int biegi = biegiComboBox.getValue();
        SkrzyniaBiegow skrzynia = new SkrzyniaBiegow("Skrzynia " + biegi + "-biegowa", 40, 3000, biegi,
                new Sprzeglo("Sprzęgło standard", 8, 600));
        Samochod nowy = new Samochod(nrRejest, model, predkoscMax, silnik, skrzynia, new Pozycja(0, 0));

        mainController.dodajSamochod(nowy);
        zamknij();
    }

    @FXML
    private void onCancelButton()
    {
        zamknij();
    }

    private void zamknij()
    {
        // bierzemy okno, w ktorym jest przycisk, i je zamykamy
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
