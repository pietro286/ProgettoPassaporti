package com.example.progettoingegneriadelsoftware;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

class JavaPostgreSqlTest {

    //private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    //private final PrintStream originalOut = System.out;

    @Test
    public void testCheckAnagraficaNonPresente() {
        // Given
        String cf = "ABC123456789";
        String name = "John";
        String surname = "Doe";
        String birthdate = "2000-01-01";
        String birthplace = "New York";

        // When
        boolean result = JavaPostgreSql.checkAnagrafica(cf, name, surname, birthdate, birthplace);

        // Then
        assertFalse(result); // Assuming the entry doesn't exist in the database
    }

    @Test
    public void testCheckAnagraficaPresente() {
        // Given
        String cf = "VSSRCR99A23L781Z";
        String name = "Riccardo";
        String surname = "Vassanelli";
        String birthdate = "1999-01-23";
        String birthplace = "Verona (VR)";

        // When
        boolean result = JavaPostgreSql.checkAnagrafica(cf, name, surname, birthdate, birthplace);

        // Then
        assertTrue(result); // Assuming the entry doesn't exist in the database
    }

}