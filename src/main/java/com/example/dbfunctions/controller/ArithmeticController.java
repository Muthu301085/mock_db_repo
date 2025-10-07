package com.example.dbfunctions.controller;

import com.example.dbfunctions.DbFunctions;
import com.example.dbfunctions.dto.ArithmeticRequest;
import com.example.dbfunctions.dto.ArithmeticResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/arithmetic")
public class ArithmeticController {

    @PostMapping("/add")
    public ResponseEntity<ArithmeticResponse> add(@RequestBody ArithmeticRequest request) {
        double result = DbFunctions.addTwoNums(request.getNum1(), request.getNum2());
        return ResponseEntity.ok(new ArithmeticResponse(result, "addition"));
    }

    @PostMapping("/subtract")
    public ResponseEntity<ArithmeticResponse> subtract(@RequestBody ArithmeticRequest request) {
        double result = DbFunctions.subtractTwoNums(request.getNum1(), request.getNum2());
        return ResponseEntity.ok(new ArithmeticResponse(result, "subtraction"));
    }

    @GetMapping("/add")
    public ResponseEntity<ArithmeticResponse> addGet(
            @RequestParam double num1,
            @RequestParam double num2) {
        double result = DbFunctions.addTwoNums(num1, num2);
        return ResponseEntity.ok(new ArithmeticResponse(result, "addition"));
    }

    @GetMapping("/subtract")
    public ResponseEntity<ArithmeticResponse> subtractGet(
            @RequestParam double num1,
            @RequestParam double num2) {
        double result = DbFunctions.subtractTwoNums(num1, num2);
        return ResponseEntity.ok(new ArithmeticResponse(result, "subtraction"));
    }
}
