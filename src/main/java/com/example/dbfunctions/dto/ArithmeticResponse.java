package com.example.dbfunctions.dto;

public class ArithmeticResponse {
    private double result;
    private String operation;

    public ArithmeticResponse() {
    }

    public ArithmeticResponse(double result, String operation) {
        this.result = result;
        this.operation = operation;
    }

    public double getResult() {
        return result;
    }

    public void setResult(double result) {
        this.result = result;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }
}
