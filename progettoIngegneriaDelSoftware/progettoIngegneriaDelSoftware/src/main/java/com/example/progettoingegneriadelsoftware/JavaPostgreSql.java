package com.example.progettoingegneriadelsoftware;

import com.example.progettoingegneriadelsoftware.Controllers.*;
import com.example.progettoingegneriadelsoftware.Enums.DateAvailability;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.*;
import java.time.LocalDate;
import java.util.logging.Level;
import java.util.logging.Logger;

public class JavaPostgreSql {
    public JavaPostgreSql() {
    }

    public static DateAvailability dateAvailability(LocalDate date, String sede) {
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String password = "1234";
        String query = "SELECT fasciaoraria1, fasciaoraria2, fasciaoraria3, fasciaoraria4, fasciaoraria5 FROM disponibilità WHERE data=? AND sede=?";
        try {
            Connection con = DriverManager.getConnection(url, user, password);
            try {
                PreparedStatement pst = con.prepareStatement(query);
                try {
                    pst.setString(1, date.toString());
                    pst.setString(2, sede);
                    ResultSet rs = pst.executeQuery();
                    if (!rs.isBeforeFirst()) {
                        return DateAvailability.EMPTY;
                    }
                    rs.next();
                    boolean[] availabilities = {rs.getBoolean(1), rs.getBoolean(2), rs.getBoolean(3), rs.getBoolean(4), rs.getBoolean(5)};
                    for (boolean availability : availabilities) {
                        if (availability) {
                            return DateAvailability.AVAILABLE;
                        }
                    }
                    return DateAvailability.FULL;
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

                throw var17;
            }
        } catch (SQLException var18) {
            Logger lgr = Logger.getLogger(JavaPostgreSql.class.getName());
            lgr.log(Level.SEVERE, var18.getMessage(), var18);
        }
        return DateAvailability.ERROR;
    }

    // cambio scena con stampa codice fiscale in CredenzialiController
    public static void transportCF1(ActionEvent event, String fxml, String cf) {
        Parent root = null;
        if (cf != null) {
            try {
                FXMLLoader loader = new FXMLLoader(JavaPostgreSql.class.getResource(fxml));
                root = loader.load();
                CredenzialiController credenzialiController = loader.getController();
                credenzialiController.displayCF(cf);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            try {
                root = FXMLLoader.load(JavaPostgreSql.class.getResource(fxml));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    // cambio scena con stampa codice fiscale in RitiroRilascioController
    public static void transportCF3(ActionEvent event, String fxml, String cf) throws IOException {
        Parent root = null;
        if (cf != null) {
            try {
                FXMLLoader loader = new FXMLLoader(JavaPostgreSql.class.getResource(fxml));
                root = loader.load();
                RitiroRilascioController ritiroRilascioController = loader.getController();
                ritiroRilascioController.displayCf(cf);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            try {
                root = FXMLLoader.load(JavaPostgreSql.class.getResource(fxml));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    // cambio scena con stampa codice fiscale in PrenotazioneRilascioController
    public static void transportCF4(ActionEvent event, String fxml, String cf) {
        Parent root = null;
        if (cf != null) {
            try {
                FXMLLoader loader = new FXMLLoader(JavaPostgreSql.class.getResource(fxml));
                root = loader.load();
                PrenotazioneRilascioController prenotazioneRilascioController = loader.getController();
                prenotazioneRilascioController.displayCf(cf);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            try {
                root = FXMLLoader.load(JavaPostgreSql.class.getResource(fxml));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    // cambio scena con stampa codice fiscalein PrenotazioneRitiroController
    public static void transportCF5(ActionEvent event, String fxml, String cf) {
        Parent root = null;
        if (cf != null) {
            try {
                FXMLLoader loader = new FXMLLoader(JavaPostgreSql.class.getResource(fxml));
                root = loader.load();
                PrenotazioneRitiroController prenotazioneRitiroController = loader.getController();
                prenotazioneRitiroController.displayCf(cf);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            try {
                root = FXMLLoader.load(JavaPostgreSql.class.getResource(fxml));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    // cambio scena con stampa sede, data ora in ConfermaRilascioController
    public static void transportSedeDataOraRilascio(ActionEvent event, String fxml, String sede, String data, String ora) {
        Parent root = null;

        if (sede != null && data != null && ora != null) {
            try {
                FXMLLoader loader = new FXMLLoader(JavaPostgreSql.class.getResource(fxml));
                root = loader.load();
                ConfermaRilascioController confermaRilascioController = loader.getController();
                confermaRilascioController.displayUser(sede, data, ora);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            try {
                root = FXMLLoader.load(JavaPostgreSql.class.getResource(fxml));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        if (root != null) {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } else {
            System.out.println("Root is null.");
        }
    }


    // cambio scena con stampa sede, data ora in ConfermaRitiroController
    public static void transportSedeDataOraRitiro(ActionEvent event, String fxml, String sede, String data, String ora) {
        Parent root = null;

        if (sede != null && data != null && ora != null) {
            try {
                FXMLLoader loader = new FXMLLoader(JavaPostgreSql.class.getResource(fxml));
                root = loader.load();
                ConfermaRitiroController confermaRitiroController = loader.getController();
                confermaRitiroController.displayUser(sede, data, ora);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            try {
                root = FXMLLoader.load(JavaPostgreSql.class.getResource(fxml));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        if (root != null) {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } else {
            System.out.println("Root is null.");
        }
    }

    // scrittura sulla tabella credenziali di username e password
    public static void writeToDatabaseCredenziali(String codicefiscale, String userPassword) {
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String password = "1234";
        String cf = codicefiscale;
        String pass = userPassword;

        String query = "INSERT INTO credenziali(cf, password) VALUES((SELECT codicefiscale FROM anagrafica WHERE codicefiscale = ?), ?)";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            try {
                PreparedStatement pst = con.prepareStatement(query);

                try {
                    pst.setString(1, cf);
                    pst.setString(2, pass);
                    pst.executeUpdate();
                    System.out.println("Sucessfully created.");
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

                if (pst != null) {
                    pst.close();
                }
            } catch (Throwable var17) {
                if (con != null) {
                    try {
                        con.close();
                    } catch (Throwable var14) {
                        var17.addSuppressed(var14);
                    }
                }

                throw var17;
            }

            if (con != null) {
                con.close();
            }
        } catch (SQLException var18) {
            Logger lgr = Logger.getLogger(JavaPostgreSql.class.getName());
            lgr.log(Level.SEVERE, var18.getMessage(), var18);
        }

    }

    // scrittura sulla tabella disponibilita
    public static void writeToDatabaseDisponibilita(String sede, String data, boolean fasciaOraria1, boolean fasciaOraria2, boolean fasciaOraria3, boolean fasciaOraria4, boolean fasciaOraria5) {
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String password = "1234";
        String query = "INSERT INTO disponibilità(sede, data, fasciaoraria1, fasciaoraria2, fasciaoraria3, fasciaoraria4, fasciaoraria5) VALUES(?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            try {
                PreparedStatement pst = con.prepareStatement(query);

                try {
                    pst.setString(1, sede);
                    pst.setString(2, data);
                    pst.setBoolean(3, fasciaOraria1);
                    pst.setBoolean(4, fasciaOraria2);
                    pst.setBoolean(5, fasciaOraria3);
                    pst.setBoolean(6, fasciaOraria4);
                    pst.setBoolean(7, fasciaOraria5);
                    pst.executeUpdate();
                    System.out.println("Sucessfully created.");
                } catch (Exception var16) {
                    if (pst != null) {
                        try {
                            pst.close();
                        } catch (Throwable var15) {
                            var16.addSuppressed(var15);
                        }
                    }

                    throw var16;
                }

                pst.close();
            } catch (Throwable var17) {
                if (con != null) {
                    try {
                        con.close();
                    } catch (Throwable var14) {
                        var17.addSuppressed(var14);
                    }
                }

                throw var17;
            }

            con.close();
        } catch (SQLException var18) {
            Logger lgr = Logger.getLogger(JavaPostgreSql.class.getName());
            lgr.log(Level.SEVERE, var18.getMessage(), var18);
        }

    }

    // scrittura sulla tabella prenotazioni_rilascio
    public static void writeToDatabaseRilascio(String sede, String data, boolean fasciaOraria1, boolean fasciaOraria2, boolean fasciaOraria3, boolean fasciaOraria4, boolean fasciaOraria5, String cf) {
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String password = "1234";
        String query = "INSERT INTO prenotazioni_rilascio(sede, data, fasciaoraria1, fasciaoraria2, fasciaoraria3, fasciaoraria4, fasciaoraria5, cf) VALUES(?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, sede);
            pst.setString(2, data);
            pst.setBoolean(3, fasciaOraria1);
            pst.setBoolean(4, fasciaOraria2);
            pst.setBoolean(5, fasciaOraria3);
            pst.setBoolean(6, fasciaOraria4);
            pst.setBoolean(7, fasciaOraria5);
            pst.setString(8, cf);
            pst.executeUpdate();
            System.out.println("Sucessfully created.");
            System.out.println("Numero di prenotazioni: " + nrPrenotazioniRilascio(sede, data, fasciaOraria1, fasciaOraria2, fasciaOraria3, fasciaOraria4, fasciaOraria5));
        } catch (SQLException sqlException) {
            System.out.println("Numero di prenotazioni massimo raggiunto.");
        }
    }

    //scrittura sulla tabella prenotazioni_ritiro
    public static void writeToDatabaseRitiro(String sede, String data, boolean fasciaOraria1, boolean fasciaOraria2, boolean fasciaOraria3, boolean fasciaOraria4, boolean fasciaOraria5, String cf) {
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String password = "1234";
        String query = "INSERT INTO prenotazioni_ritiro(sede, data, fasciaoraria1, fasciaoraria2, fasciaoraria3, fasciaoraria4, fasciaoraria5, cf) VALUES(?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            Connection con = DriverManager.getConnection(url, user, password);
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, sede);
            pst.setString(2, data);
            pst.setBoolean(3, fasciaOraria1);
            pst.setBoolean(4, fasciaOraria2);
            pst.setBoolean(5, fasciaOraria3);
            pst.setBoolean(6, fasciaOraria4);
            pst.setBoolean(7, fasciaOraria5);
            pst.setString(8, cf);
            pst.executeUpdate();
            System.out.println("Sucessfully created.");
            System.out.println("Numero di prenotazioni: " + nrPrenotazioniRitiro(sede, data, fasciaOraria1, fasciaOraria2, fasciaOraria3, fasciaOraria4, fasciaOraria5));
        } catch (SQLException sqlException) {
            System.out.println("Numero di prenotazioni massimo raggiunto.");
        }
    }

    public static void checkLogin(ActionEvent event, Label checkLabel, String cf, String password) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "1234");
            preparedStatement = connection.prepareStatement("SELECT password FROM credenziali WHERE cf = ?");
            preparedStatement.setString(1, cf);
            resultSet = preparedStatement.executeQuery();

            if (!resultSet.isBeforeFirst()) {
                checkLabel.setText("Utente non registrato.");
            } else {
                while (resultSet.next()) {
                    String retrivedPassword = resultSet.getString("password");
                    if (retrivedPassword.equals(password)) {
                        transportCF3(event, "ritiroRilascio.fxml", cf);
                    } else {
                        checkLabel.setText("La password non corrisponde!");
                    }
                }
            }

        } catch (SQLException | IOException e) {
            e.printStackTrace();
        } finally {
            if (resultSet != null) {
                try {
                    resultSet.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (preparedStatement != null) {
                try {
                    preparedStatement.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static boolean[] checkDisponibilitaOrario(String sede, String data) {
        boolean[] disponibilita = new boolean[5];
        try {
            Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "1234");
            PreparedStatement preparedStatement = connection.prepareStatement("SELECT fasciaoraria1, fasciaoraria2, fasciaoraria3, fasciaoraria4, fasciaoraria5  FROM disponibilità WHERE sede = ? AND data = ?;");
            preparedStatement.setString(1, sede);
            preparedStatement.setString(2, data);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    for (int i = 0; i < 5; i++) {
                        disponibilita[i] = resultSet.getBoolean(i + 1);
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return disponibilita;
    }

    public static boolean checkRilascio(String cf) {
        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "1234")) {
            String query = "SELECT COUNT(*) FROM prenotazioni_rilascio WHERE cf = ?";

            try (PreparedStatement pst = conn.prepareStatement(query)) {
                pst.setString(1, cf);

                try (ResultSet resultSet = pst.executeQuery()) {
                    if (resultSet.next()) {
                        int count = resultSet.getInt(1);
                        return count > 0;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean checkRitiro(String cf) {
        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "1234")) {
            String query = "SELECT COUNT(*) FROM prenotazioni_ritiro WHERE cf = ?";

            try (PreparedStatement pst = conn.prepareStatement(query)) {
                pst.setString(1, cf);

                try (ResultSet resultSet = pst.executeQuery()) {
                    if (resultSet.next()) {
                        int count = resultSet.getInt(1);
                        return count > 0;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    public static boolean haCredenziali(String cf) {
        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "1234")) {
            String query = "SELECT COUNT(*) AS is_presente FROM credenziali WHERE cf = ?";

            try (PreparedStatement pst = conn.prepareStatement(query)) {
                pst.setString(1, cf);

                try (ResultSet resultSet = pst.executeQuery()) {
                    if (resultSet.next()) {
                        int count = resultSet.getInt("is_presente");
                        return count > 0;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean checkAnagrafica(String cf, String name, String surname, String birthdate, String birthplace) {
        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "1234")) {
            String query = "SELECT * FROM anagrafica WHERE codicefiscale = ? AND nome = ? AND cognome = ? AND datanascita = ? AND luogonascita = ?";

            try (PreparedStatement pst = conn.prepareStatement(query)) {
                pst.setString(1, cf);
                pst.setString(2, name);
                pst.setString(3, surname);
                pst.setString(4, birthdate);
                pst.setString(5, birthplace);

                try (ResultSet resultSet = pst.executeQuery()) {
                    return resultSet.next();
                }
            }catch (SQLException e) {
                e.printStackTrace();
                return false;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static int nrPrenotazioniRilascio(String sede, String data, boolean fasciaOraria1, boolean fasciaOraria2, boolean fasciaOraria3, boolean fasciaOraria4, boolean fasciaOraria5) {
        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "1234")) {
            String query = "SELECT COUNT(*) AS numero_prenotazioni FROM prenotazioni_rilascio WHERE sede = ? AND data = ? AND fasciaoraria1 = ? AND fasciaoraria2 = ? AND fasciaoraria3 = ? AND fasciaoraria4 = ? AND fasciaoraria5 = ?";

            try (PreparedStatement pst = conn.prepareStatement(query)) {
                pst.setString(1, sede);
                pst.setString(2, data);
                pst.setBoolean(3, fasciaOraria1);
                pst.setBoolean(4, fasciaOraria2);
                pst.setBoolean(5, fasciaOraria3);
                pst.setBoolean(6, fasciaOraria4);
                pst.setBoolean(7, fasciaOraria5);

                try (ResultSet resultSet = pst.executeQuery()) {
                    if (resultSet.next()) {
                        return resultSet.getInt("numero_prenotazioni");
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static int nrPrenotazioniRitiro(String sede, String data, boolean fasciaOraria1, boolean fasciaOraria2, boolean fasciaOraria3, boolean fasciaOraria4, boolean fasciaOraria5) {
        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "1234")) {
            String query = "SELECT COUNT(*) AS numero_prenotazioni FROM prenotazioni_ritiro WHERE sede = ? AND data = ? AND fasciaoraria1 = ? AND fasciaoraria2 = ? AND fasciaoraria3 = ? AND fasciaoraria4 = ? AND fasciaoraria5 = ?";

            try (PreparedStatement pst = conn.prepareStatement(query)) {
                pst.setString(1, sede);
                pst.setString(2, data);
                pst.setBoolean(3, fasciaOraria1);
                pst.setBoolean(4, fasciaOraria2);
                pst.setBoolean(5, fasciaOraria3);
                pst.setBoolean(6, fasciaOraria4);
                pst.setBoolean(7, fasciaOraria5);

                try (ResultSet resultSet = pst.executeQuery()) {
                    if (resultSet.next()) {
                        return resultSet.getInt("numero_prenotazioni");
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

}
