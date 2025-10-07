package com.example.dbfunctions;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DbFunctionsTest {

    @Test
    public void testAddTwoNums_PositiveNumbers() {
        double result = DbFunctions.addTwoNums(10.5, 20.3);
        assertEquals(30.8, result, 0.0001);
    }

    @Test
    public void testAddTwoNums_NegativeNumbers() {
        double result = DbFunctions.addTwoNums(-5.0, -3.0);
        assertEquals(-8.0, result, 0.0001);
    }

    @Test
    public void testAddTwoNums_MixedNumbers() {
        double result = DbFunctions.addTwoNums(10.0, -5.0);
        assertEquals(5.0, result, 0.0001);
    }

    @Test
    public void testAddTwoNums_WithZero() {
        double result = DbFunctions.addTwoNums(7.5, 0.0);
        assertEquals(7.5, result, 0.0001);
    }

    @Test
    public void testSubtractTwoNums_PositiveNumbers() {
        double result = DbFunctions.subtractTwoNums(20.5, 10.3);
        assertEquals(10.2, result, 0.0001);
    }

    @Test
    public void testSubtractTwoNums_NegativeNumbers() {
        double result = DbFunctions.subtractTwoNums(-5.0, -3.0);
        assertEquals(-2.0, result, 0.0001);
    }

    @Test
    public void testSubtractTwoNums_MixedNumbers() {
        double result = DbFunctions.subtractTwoNums(10.0, -5.0);
        assertEquals(15.0, result, 0.0001);
    }

    @Test
    public void testSubtractTwoNums_WithZero() {
        double result = DbFunctions.subtractTwoNums(7.5, 0.0);
        assertEquals(7.5, result, 0.0001);
    }

    @Test
    public void testSubtractTwoNums_ResultingInZero() {
        double result = DbFunctions.subtractTwoNums(5.0, 5.0);
        assertEquals(0.0, result, 0.0001);
    }
}
