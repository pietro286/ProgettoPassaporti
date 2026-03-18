package com.example.progettoingegneriadelsoftware.Controllers;

import com.example.progettoingegneriadelsoftware.JavaPostgreSql;
import com.example.progettoingegneriadelsoftware.Main;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;

import java.io.IOException;

public class CredenzialiController {

    @FXML
    private Button confirmButton;

    @FXML
    private PasswordField passwordPasswordField;

    @FXML
    private Label messageLabel1;

    @FXML
    private Label messageLabel2;

    @FXML
    private Label messageLabel3;

    @FXML
    private static Label cfLabel = new Label();

    private boolean verificaClicked = false;

    public void verificaClicked() {
        if (passwordPasswordField.getLength() != 4) {
            messageLabel2.setOpacity(0);
            messageLabel3.setOpacity(0);
            messageLabel1.setOpacity(1);
            messageLabel1.setText("Inserire una password di esattamente quattro caratteri.");
        } else {
            messageLabel3.setOpacity(0);
            messageLabel1.setOpacity(0);
            messageLabel2.setOpacity(1);
            messageLabel2.setText("Password accettata, premi conferma per salvarla.");
            verificaClicked = true;
            checkActionsAndShowConfirmButton();
        }
    }

    @FXML
    public void getText() {
    }

    @FXML
    public void passToLogin() throws IOException {
        Main m = new Main();
        m.changeScene1("cittadinoLogin.fxml");
    }

    public void getData() {
        if (passwordPasswordField.getText().isEmpty()) {
            messageLabel1.setOpacity(0);
            messageLabel2.setOpacity(0);
            messageLabel3.setOpacity(1);
            messageLabel3.setText("Il campo password non può essere vuoto.");
        } else {
            JavaPostgreSql.writeToDatabaseCredenziali(cfLabel.getText(), this.passwordPasswordField.getText());
            messageLabel2.setText("Password creata correttamente, torna al login.");
        }

    }

    public void displayCF(String cf) {
        cfLabel.setText(cf);
    }

    @FXML
    void passToRegistrazione(ActionEvent event) throws IOException {
        Main m = new Main();
        m.changeScene1("registrazione.fxml");
    }

    public void checkActionsAndShowConfirmButton(){
        if (verificaClicked) {
            confirmButton.setDisable(false);
            passwordPasswordField.setDisable(true);
        }
    }

}