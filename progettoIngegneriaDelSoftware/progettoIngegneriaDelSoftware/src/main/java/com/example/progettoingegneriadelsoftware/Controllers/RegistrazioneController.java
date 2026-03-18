package com.example.progettoingegneriadelsoftware.Controllers;

import com.example.progettoingegneriadelsoftware.JavaPostgreSql;
import com.example.progettoingegneriadelsoftware.Main;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.text.TextAlignment;

import java.io.IOException;
import java.sql.SQLException;

public class RegistrazioneController {

    @FXML
    private TextField cognomeTextField;

    @FXML
    private DatePicker dataNDatePicker;

    @FXML
    private TextField luogoNTextField;

    @FXML
    private TextField nomeTextField;

    @FXML
    private TextField codiceFTextField;

    @FXML
    private Label messageLabel;

    @FXML
    private Label checkLabel;
    @FXML
    private Label checkCF;

    @FXML
    public void goToCredenziali() throws IOException {
        Main m = new Main();
        m.changeScene1("credenziali.fxml");
    }

    @FXML
    public void getText() {

    }

    public void getData(ActionEvent event) throws IOException {
        if (dataNDatePicker.getValue() != null) {
            boolean isPresenteCredenziali = JavaPostgreSql.haCredenziali(this.codiceFTextField.getText());
            boolean isPresenteAnagrafica = JavaPostgreSql.checkAnagrafica(this.codiceFTextField.getText(), this.nomeTextField.getText(), this.cognomeTextField.getText(), this.dataNDatePicker.getValue().toString(), this.luogoNTextField.getText());
            if (isPresenteCredenziali) {
                checkLabel.setText("Utente già registrato, tornare al login.");
            }
            else if (isPresenteAnagrafica) {
                String cf = codiceFTextField.getText();
                JavaPostgreSql.transportCF1(event, "credenziali.fxml", cf);
                goToCredenziali();

            } else if (nomeTextField.getText().isEmpty() || cognomeTextField.getText().isEmpty() || dataNDatePicker.getValue() == null || luogoNTextField.getText().isEmpty() || codiceFTextField.getText().isEmpty()) {
                checkLabel.setText("Inserire tutti i dati prima di proseguire!");
            } else if (codiceFTextField.getText().length() != 16) {
                checkCF.setText("Errore.");
            } else {
                messageLabel.setText("Utente non trovato. Controlla che i dati inseriti siano corretti,\naltrimenti contatta la questura all'indirizzo: assistenza.passaporto@questura.it");
                messageLabel.setTextAlignment(TextAlignment.CENTER);
            }
        } else {
            checkLabel.setText("Inserire tutti i dati prima di proseguire!");
        }
    }


    @FXML
    void passToLogin() throws IOException {
        Main m = new Main();
        m.changeScene1("cittadinoLogin.fxml");
    }

}
