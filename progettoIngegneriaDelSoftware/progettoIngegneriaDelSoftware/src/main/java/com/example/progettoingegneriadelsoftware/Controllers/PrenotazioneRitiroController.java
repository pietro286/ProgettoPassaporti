package com.example.progettoingegneriadelsoftware.Controllers;

import com.example.progettoingegneriadelsoftware.Enums.DateAvailability;
import com.example.progettoingegneriadelsoftware.JavaPostgreSql;
import com.example.progettoingegneriadelsoftware.Main;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.paint.Color;
import java.time.LocalDate;


import java.io.IOException;
import java.net.URL;
import java.sql.*;
import java.time.DayOfWeek;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;

import static com.example.progettoingegneriadelsoftware.JavaPostgreSql.*;


public class PrenotazioneRitiroController implements Initializable {

    @FXML
    private DatePicker myDatePicker;

    @FXML
    private ComboBox<String> sedi;

    @FXML
    private ComboBox<String> fasceOrarie;

    @FXML
    private Button confirmButton;

    @FXML
    private Label cfLabel;
    @FXML
    private Label checkLabel;

    public void displayCf(String cf) {
        cfLabel.setText(cf);
    }

    private boolean sedeClicked = false;
    private boolean dataClicked = false;
    private boolean orariClicked = false;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        myDatePicker.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);

                if (isHoliday(date)) {
                    setTextFill(Color.RED);
                } else if (date.getDayOfWeek() == DayOfWeek.SATURDAY || date.getDayOfWeek() == DayOfWeek.SUNDAY
                        || date.isBefore(LocalDate.now())) {
                    setTextFill(Color.GREY);
                } else if (cannotBook(cfLabel.getText(), date).equals(DateAvailability.RESTRICTION)){
                    setTextFill((Color.RED));
                } else {
                    switch (dateAvailability(date, sedi.getValue())) {
                        case FULL -> setTextFill(Color.RED);
                        case EMPTY -> setTextFill(Color.ORANGE);
                        case AVAILABLE -> setTextFill(Color.GREEN);
                        default -> setTextFill(Color.BLUE);
                    }
                }
            }
        });
        sedi.setItems(FXCollections.observableArrayList("Roma", "Verona", "Milano"));
    }

    public void sedeClicked() {
        sedeClicked = true;
        checkActionsAndLoadOrari();
    }

    public void dataClicked() {
        dataClicked = true;
        checkActionsAndLoadOrari();
    }
    public void orariClicked() {
        orariClicked = true;
        checkActionsAndShowConfirmButton();
    }

    public void checkActionsAndLoadOrari() {
        if (sedeClicked && dataClicked) {
            boolean[] disponibilita = JavaPostgreSql.checkDisponibilitaOrario(sedi.getValue(), myDatePicker.getValue().toString());
            String[] orari = {"09:00-10:00", "10:00-11:00", "11:00-12:00", "15:00-16:00", "16:00-17:00"};
            List<String> orariDisponibili = new ArrayList<>();
            for (int i = 0; i < 5; i++) {
                if (disponibilita[i]) {
                    orariDisponibili.add(orari[i]);
                }
            }
            fasceOrarie.setItems(FXCollections.observableArrayList(orariDisponibili));
            fasceOrarie.setDisable(false);
        }
    }
    public void checkActionsAndShowConfirmButton(){
        if (sedeClicked && dataClicked && orariClicked) {
            confirmButton.setDisable(false);
        }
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

        if (date.getMonth() == Month.DECEMBER && date.getDayOfMonth() == 26) {
            return true;
        }

        return false;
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

    private static String url = "jdbc:postgresql://localhost:5432/postgres";
    private static String user = "postgres";
    private static String password = "1234";

    private static Connection con;

    private static boolean connected = false;

    private static void checkConnection(){
        if(connected)
            return;
        try {
            con = DriverManager.getConnection(url, user, password);
            connected = true;
        } catch (SQLException var18) {
            Logger lgr = Logger.getLogger(JavaPostgreSql.class.getName());
            lgr.log(Level.SEVERE, var18.getMessage(), var18);
        }
    }


    public static DateAvailability cannotBook(String cf, LocalDate dpDay){
        String query = "SELECT data FROM prenotazioni_rilascio WHERE cf=?";
        checkConnection();
        try {
            PreparedStatement pst = con.prepareStatement(query);
            try {
                pst.setString(1, cf);
                ResultSet rs = pst.executeQuery();
                rs.next();
                LocalDate date = rs.getDate(1).toLocalDate();
                if (dpDay.isBefore(date.plusDays(30))) {
                    return DateAvailability.RESTRICTION;
                }
            } catch (Throwable var16) {
                if (pst != null) {
                    try {
                        pst.close();
                    } catch (Throwable var15) {
                        var16.addSuppressed(var15);
                    }
                }
                throw var16;
            }
        } catch (Throwable var17) {
            if (con != null) {
                try {
                    con.close();
                } catch (Throwable var14) {
                    var17.addSuppressed(var14);
                }
            }

            Logger lgr = Logger.getLogger(JavaPostgreSql.class.getName());
            lgr.log(Level.SEVERE, var17.getMessage(), var17);
        }

        return DateAvailability.ERROR;
    }

    @FXML
    public void logout() throws IOException {
        Main m = new Main();
        m.changeScene1("cittadinoLogin.fxml");
    }

    @FXML
    void confirmPrenotazioneRitiro(ActionEvent event) throws IOException {
        boolean isPresente = JavaPostgreSql.checkRitiro(cfLabel.getText());
        int nr_prenotazioni = JavaPostgreSql.nrPrenotazioniRitiro(this.sedi.getValue(), this.myDatePicker.getValue().toString(), this.fasceOrarie.getValue().contains("09:00-10:00"), this.fasceOrarie.getValue().contains("10:00-11:00"), this.fasceOrarie.getValue().contains("11:00-12:00"), this.fasceOrarie.getValue().contains("15:00-16:00"), this.fasceOrarie.getValue().contains("16:00-17:00"));
        if(isPresente) {
            checkLabel.setText("Hai già una prenotazione attiva.");
        }
        else if (nr_prenotazioni >= 2) {
            checkLabel.setText("Numero massimo di prenotazioni per questa fascia oraria raggiunto.");
        }
        else {
            JavaPostgreSql.writeToDatabaseRitiro(this.sedi.getValue(), this.myDatePicker.getValue().toString(), this.fasceOrarie.getValue().contains("09:00-10:00"), this.fasceOrarie.getValue().contains("10:00-11:00"), this.fasceOrarie.getValue().contains("11:00-12:00"), this.fasceOrarie.getValue().contains("15:00-16:00"), this.fasceOrarie.getValue().contains("16:00-17:00"), this.cfLabel.getText());
            String sede = sedi.getValue();
            String data = myDatePicker.getValue().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
            String ora = fasceOrarie.getValue();
            if (sede != null && ora != null) {
                transportSedeDataOraRitiro(event, "confermaRitiro.fxml", sede, data, ora);
            }
        }
    }

}