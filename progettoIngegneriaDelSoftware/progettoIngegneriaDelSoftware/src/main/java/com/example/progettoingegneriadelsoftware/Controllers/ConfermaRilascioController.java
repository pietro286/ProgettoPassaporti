package com.example.progettoingegneriadelsoftware.Controllers;

import com.example.progettoingegneriadelsoftware.Main;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.io.IOException;

public class ConfermaRilascioController {

    @FXML
    private Label dataLabel;

    @FXML
    private Label oraLabel;

    @FXML
    private Label sedeLabel;


    public void displayUser(String sede, String data, String ora) {
        sedeLabel.setText(sede);
        dataLabel.setText(data);
        oraLabel.setText(ora);
    }

    @FXML
    void passToLogin() throws IOException {
        Main m = new Main();
        m.changeScene1("cittadinoLogin.fxml");
    }
}
