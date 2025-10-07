package com.example.dbfunctions;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class DbProceduresTest {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    public void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    public void testAddNumbers_PrintsCorrectSum() {
        DbProcedures.addNumbers(10.0, 5.0);
        String output = outContent.toString().trim();
        assertEquals("The sum is: 15.0", output);
    }

    @Test
    public void testAddNumbers_WithNegativeNumbers() {
        DbProcedures.addNumbers(-10.0, -5.0);
        String output = outContent.toString().trim();
        assertEquals("The sum is: -15.0", output);
    }

    @Test
    public void testAddNumbers_WithDecimalNumbers() {
        DbProcedures.addNumbers(10.5, 20.3);
        String output = outContent.toString().trim();
        assertEquals("The sum is: 30.8", output);
    }

    @Test
    public void testSubtractNumbers_PrintsCorrectDifference() {
        DbProcedures.subtractNumbers(20.0, 5.0);
        String output = outContent.toString().trim();
        assertEquals("The difference is: 15.0", output);
    }

    @Test
    public void testSubtractNumbers_WithNegativeNumbers() {
        DbProcedures.subtractNumbers(-10.0, -5.0);
        String output = outContent.toString().trim();
        assertEquals("The difference is: -5.0", output);
    }

    @Test
    public void testSubtractNumbers_WithDecimalNumbers() {
        DbProcedures.subtractNumbers(20.5, 10.3);
        String output = outContent.toString().trim();
        assertEquals("The difference is: 10.2", output);
    }
}
