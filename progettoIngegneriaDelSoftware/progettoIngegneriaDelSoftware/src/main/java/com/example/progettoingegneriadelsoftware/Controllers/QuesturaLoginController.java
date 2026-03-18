package com.example.progettoingegneriadelsoftware.Controllers;

import com.example.progettoingegneriadelsoftware.Main;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;


import java.io.IOException;


public class QuesturaLoginController {

    @FXML
    private PasswordField passwordPasswordField;

    @FXML
    private TextField usernameTextField;

    @FXML
    private Text messageLable;

    @FXML
    public void getText() {

    }

    @FXML
    public void login() throws IOException {
        checkLogin();
    }

    public void checkLogin() throws IOException {
        Main m = new Main();
        if((usernameTextField.getText().toString().equals("Personale00") && passwordPasswordField.getText().toString().equals("0000")) && (!usernameTextField.getText().toString().isEmpty() && !passwordPasswordField.getText().toString().isEmpty())){
            m.changeScene1("gestioneQuestura.fxml");
        } else {
            messageLable.setText("Username o pasword errati!");
        }

    }

    @FXML
    void passToHomePage() throws IOException {
        Main m = new Main();
        m.changeScene1("homePage.fxml");
    }

}