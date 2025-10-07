package com.example.dbfunctions.controller;

import com.example.dbfunctions.dto.ArithmeticRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class ArithmeticControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testAddEndpoint() throws Exception {
        ArithmeticRequest request = new ArithmeticRequest(10.0, 5.0);
        
        mockMvc.perform(post("/api/arithmetic/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(15.0))
                .andExpect(jsonPath("$.operation").value("addition"));
    }

    @Test
    public void testSubtractEndpoint() throws Exception {
        ArithmeticRequest request = new ArithmeticRequest(20.0, 5.0);
        
        mockMvc.perform(post("/api/arithmetic/subtract")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(15.0))
                .andExpect(jsonPath("$.operation").value("subtraction"));
    }

    @Test
    public void testAddGetEndpoint() throws Exception {
        mockMvc.perform(get("/api/arithmetic/add")
                .param("num1", "10.0")
                .param("num2", "5.0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(15.0))
                .andExpect(jsonPath("$.operation").value("addition"));
    }

    @Test
    public void testSubtractGetEndpoint() throws Exception {
        mockMvc.perform(get("/api/arithmetic/subtract")
                .param("num1", "20.0")
                .param("num2", "5.0"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(15.0))
                .andExpect(jsonPath("$.operation").value("subtraction"));
    }

    @Test
    public void testAddWithNegativeNumbers() throws Exception {
        ArithmeticRequest request = new ArithmeticRequest(-10.0, -5.0);
        
        mockMvc.perform(post("/api/arithmetic/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(-15.0));
    }

    @Test
    public void testSubtractWithNegativeNumbers() throws Exception {
        ArithmeticRequest request = new ArithmeticRequest(-10.0, -5.0);
        
        mockMvc.perform(post("/api/arithmetic/subtract")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.result").value(-5.0));
    }
}
