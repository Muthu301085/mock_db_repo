package com.example.dbfunctions;

public class DbProcedures {

    public static void addNumbers(double num1, double num2) {
        double result = DbFunctions.addTwoNums(num1, num2);
        System.out.println("The sum is: " + result);
    }

    public static void subtractNumbers(double num1, double num2) {
        double result = DbFunctions.subtractTwoNums(num1, num2);
        System.out.println("The difference is: " + result);
    }
}
