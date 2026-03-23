package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.*;

// potrebno za Datoteka
import javafx.stage.FileChooser;
import java.io.File;

public class MainController {
    @FXML private TextField imeField;
    @FXML private TextField tipField;
    @FXML private TextField terminField;
    @FXML private Label sporociloLabel;

    @FXML private RadioButton prijavaRadio;
    @FXML private RadioButton odjavaRadio;
    @FXML private RadioButton spremeniRadio;

    @FXML private Button akcijaButton;

    @FXML private ComboBox<String> comboBox;
    @FXML private Spinner<Integer> spinner;

    @FXML private Label statusLabel;
    @FXML private TextArea textArea;


    // Začetno stanje:

    public void initialize() {
        // na začetku onemogočimo polja, omogočimo jih v Uredi
        imeField.setDisable(true);
        tipField.setDisable(true);
        terminField.setDisable(true);

        // elementi v combobox zacetni:
        comboBox.getItems().add("Laura; Fitnes; Ponedeljek 8:00");
        comboBox.getSelectionModel().selectFirst();

        // spinner damo od 0-20
        spinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 20, 0));
    }


    // logika kaj se zgodi, ko pritisnemo dolocene gumbe/polja/...

    @FXML
    private void omogociIme() {
        imeField.setDisable(!imeField.isDisabled());
        statusLabel.setText("Omogočeno: Ime");
    }

    @FXML
    private void omogociTip() {
        tipField.setDisable(!tipField.isDisabled());
        statusLabel.setText("Omogočeno: Tip vadbe");
    }

    @FXML
    private void omogociTermin() {
        terminField.setDisable(!terminField.isDisabled());
        statusLabel.setText("Omogočeno: Termin");
    }

    // ko izberemo element => napolni textfield
    @FXML
    private void comboChanged() {
        String selected = comboBox.getValue();

        if(selected != null) {
            String[] parts = selected.split(";");

            if(parts.length == 3) {
                imeField.setText(parts[0].trim());
                tipField.setText(parts[1].trim());
                terminField.setText(parts[2].trim());
            }
        }
    }

    // zdaj pa gremo na gumb Izvedi akcijo
    @FXML
    private void izvediAkcijo() {
        String ime = imeField.getText();
        String tip = tipField.getText();
        String termin = terminField.getText();

        String zapis = ime + "; " + tip + "; " + termin;

        if(prijavaRadio.isSelected()) {
            sporociloLabel.setText("Prijavljam udeleženca");

            if(!ime.isEmpty() && !tip.isEmpty() && !termin.isEmpty() && !comboBox.getItems().contains(zapis)) {
                comboBox.getItems().add(zapis);
                comboBox.setValue(zapis); // updates the combobox so we see the selected value that we just added
            }
        }
        else if(odjavaRadio.isSelected()) {
            sporociloLabel.setText("Odjavljam udeleženca");

            String selected = comboBox.getValue();
            if(selected != null) {
                comboBox.getItems().remove(selected);
            }
        }
        else if(spremeniRadio.isSelected()) {
            sporociloLabel.setText("Spreminjam termin");

            int index = comboBox.getSelectionModel().getSelectedIndex();
            if(index >= 0) {
                comboBox.getItems().set(index, zapis);
            }
        }
    }

    // spiner logika
    @FXML
    private void spinnerChanged() {
        int index = spinner.getValue();

        if(index < comboBox.getItems().size()) {
            sporociloLabel.setText(comboBox.getItems().get(index));
        }
        else {
            sporociloLabel.setText("Ni elementa");
        }
    }

    // Tukaj je del za Datoteka:
    // 1. Odpri
    @FXML
    private void odpriDatoteko() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Izberi datoteko");

        File file = fileChooser.showOpenDialog(null);

        if(file != null) {
            statusLabel.setText("Odprta datoteka: " + file.getName());
        }
    }
    // kle nam itak ni treba dejansko brati vsebine, torej to zadostuje

    // 2. Pobriši
    @FXML
    private void pobrisi() {
        sporociloLabel.setText("");
        statusLabel.setText("Počiščeno");
    }

    // 3. Izhod
    @FXML
    private void izhod() {
        System.exit(0);
    }

    // Pogled -> 'Izpiši vse'
    @FXML
    private void izpisiVse() {
        StringBuilder sb = new StringBuilder();

        for(String item : comboBox.getItems()) {
            sb.append(item).append("\n");
        }

        textArea.setText(sb.toString());
        statusLabel.setText("Izpis vseh elementov");
    }

    // Pomoč - extra: info about the program and how it works (help) make's a popup
    @FXML
    private void navodila() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Navodila");
        alert.setHeaderText("Kako uporabljati program");

        alert.setContentText(
                "1. Omogoči polja v meniju Uredi.\n" +
                "2. Vnesi ime, vadbo in termin.\n" +
                "3. Izberi akcijo (prijava, odjava, sprememba).\n" +
                "4. Klikni 'Izvedi akcijo'."
        );
        alert.showAndWait();
    }
}
