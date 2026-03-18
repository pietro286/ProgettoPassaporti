package com.example.progettoingegneriadelsoftware.Controllers;

import com.example.progettoingegneriadelsoftware.JavaPostgreSql;
import com.example.progettoingegneriadelsoftware.Main;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;

import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;


public class CittadinoLoginController implements Initializable {

    @FXML
    private Button loginButton;

    @FXML
    private PasswordField passwordPasswordField;

    @FXML
    private TextField cfTextField;

    @FXML
    private Label checkLabel;

    @FXML
    public void getText() {

    }

    @FXML
    public void goToRegistration() throws IOException {
        Main m = new Main();
        m.changeScene1("registrazione.fxml");

    }

    @Override
    public void initialize(URL location, ResourceBundle resource) {
        loginButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                if (cfTextField.getText().isEmpty() || passwordPasswordField.getText().isEmpty()) {
                    checkLabel.setText("password non inserita.");
                } else {
                    JavaPostgreSql.checkLogin(event, checkLabel, cfTextField.getText(), passwordPasswordField.getText());
                }
            }
        });

    }

    @FXML
    void passToHome() throws IOException {
        Main m = new Main();
        m.changeScene1("homePage.fxml");
    }

    @FXML
    public void login(){
    }
}