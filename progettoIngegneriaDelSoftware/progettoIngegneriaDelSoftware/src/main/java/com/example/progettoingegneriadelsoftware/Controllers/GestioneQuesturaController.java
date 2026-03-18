package com.example.progettoingegneriadelsoftware.Controllers;

import com.example.progettoingegneriadelsoftware.JavaPostgreSql;
import com.example.progettoingegneriadelsoftware.Main;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.net.URL;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.util.ResourceBundle;

public class GestioneQuesturaController implements Initializable {

    @FXML
    private CheckBox slot1;

    @FXML
    private CheckBox slot2;

    @FXML
    private CheckBox slot3;

    @FXML
    private CheckBox slot4;

    @FXML
    private CheckBox slot5;

    @FXML
    private DatePicker myDatePicker;

    @FXML
    private Label checkLabel;

    @FXML
    private ComboBox<String> sedi;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        myDatePicker.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);

                if (isHoliday(date)) {
                    setTextFill(Color.RED);
                } else if (date.getDayOfWeek() == DayOfWeek.SATURDAY || date.getDayOfWeek() == DayOfWeek.SUNDAY) {
                    setTextFill(Color.GREY);
                } else {
                    setTextFill(Color.GREEN);
                }
            }
        });
        sedi.setItems(FXCollections.observableArrayList("Roma", "Verona", "Milano"));
    }

    private boolean isHoliday(LocalDate date) {
        int year = date.getYear();

        if (date.getMonth() == Month.JANUARY && date.getDayOfMonth() == 1) {
            return true;
        }

        if (date.getMonth() == Month.JANUARY && date.getDayOfMonth() == 6) {
            return true;
        }

        LocalDate easter = calculateEaster(year);
        if (date.equals(easter) || date.equals(easter.plusDays(1)) || date.equals(easter.plusDays(39))) {
            return true;
        }

        if (date.getMonth() == Month.MAY && date.getDayOfMonth() == 1) {
            return true;
        }

        if (date.getMonth() == Month.JUNE && date.getDayOfMonth() == 2) {
            return true;
        }

        if (date.getMonth() == Month.AUGUST && date.getDayOfMonth() == 15) {
            return true;
        }

        if (date.getMonth() == Month.NOVEMBER && date.getDayOfMonth() == 1) {
            return true;
        }
        if (date.getMonth() == Month.DECEMBER && date.getDayOfMonth() == 8) {
            return true;
        }
        if (date.getMonth() == Month.DECEMBER && date.getDayOfMonth() == 25) {
            return true;
        }

        return date.getMonth() == Month.DECEMBER && date.getDayOfMonth() == 26;
    }

    private LocalDate calculateEaster(int year) {
        int a = year % 19;
        int b = year / 100;
        int c = year % 100;
        int d = b / 4;
        int e = b % 4;
        int f = (b + 8) / 25;
        int g = (b - f + 1) / 3;
        int h = (19 * a + b - d - g + 15) % 30;
        int i = c / 4;
        int k = c % 4;
        int l = (32 + 2 * e + 2 * i - h - k) % 7;
        int m = (a + 11 * h + 22 * l) / 451;

        int month = (h + l - 7 * m + 114) / 31;
        int day = ((h + l - 7 * m + 114) % 31) + 1;

        return LocalDate.of(year, Month.of(month), day);
    }

    @FXML
    void addDisponibilita() {
            JavaPostgreSql.writeToDatabaseDisponibilita(this.sedi.getValue(), this.myDatePicker.getValue().toString(), this.slot1.isSelected(), this.slot2.isSelected(), this.slot3.isSelected(), this.slot4.isSelected(), this.slot5.isSelected());
            checkLabel.setText("Disponibilità aggiornate.");
        }


    @FXML
    void getText() {

    }

    @FXML
    void passToQuesturaLogin() throws IOException {
        Main m = new Main();
        m.changeScene1("questuraLogin.fxml");
    }

}

