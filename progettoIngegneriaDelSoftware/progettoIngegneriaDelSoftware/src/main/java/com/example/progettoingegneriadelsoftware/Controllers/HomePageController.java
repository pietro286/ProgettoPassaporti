package com.example.progettoingegneriadelsoftware.Controllers;

import com.example.progettoingegneriadelsoftware.Main;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import java.io.IOException;

public class HomePageController {

    @FXML
    public void goToLogin(ActionEvent event) throws IOException {
        Main m = new Main();
        m.changeScene1("cittadinoLogin.fxml");

    }
    @FXML
    public void goToQuestura(ActionEvent event) throws IOException {
        Main m = new Main();
        m.changeScene1("questuraLogin.fxml");

    }

}