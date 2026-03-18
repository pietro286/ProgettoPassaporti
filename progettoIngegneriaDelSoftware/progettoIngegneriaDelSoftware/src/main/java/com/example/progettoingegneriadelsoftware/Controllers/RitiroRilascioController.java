package com.example.progettoingegneriadelsoftware.Controllers;

import com.example.progettoingegneriadelsoftware.JavaPostgreSql;
import com.example.progettoingegneriadelsoftware.Main;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;


import java.io.IOException;

import static com.example.progettoingegneriadelsoftware.JavaPostgreSql.*;

public class RitiroRilascioController {

    @FXML
    private Label cfLabel;
    @FXML
    private Label checkLabel;

    public void displayCf(String cf) {
        cfLabel.setText(cf);
    }

    @FXML
    public void logout() throws IOException {
        Main m = new Main();
        m.changeScene1("cittadinoLogin.fxml");
    }

    @FXML
    public void PassToRilascio(ActionEvent event) throws IOException {
        String cf = cfLabel.getText();
        transportCF4(event, "prenotazioneRilascio.fxml", cf);
    }

    @FXML
    public void PassToRitiro(ActionEvent event) throws IOException {
        String cf = cfLabel.getText();
        boolean isPresente = JavaPostgreSql.checkRilascio(cfLabel.getText());
        if(!isPresente) {
            checkLabel.setText("Devi prima prenotare il rilascio.");
        } else {
            transportCF5(event, "prenotazioneRitiro.fxml",cf);
        }
    }
}