package com.student.calculator;

import com.student.calculator.controller.CalculatorController;
import com.student.calculator.service.CalculatorService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.RequestParam;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import static org.junit.jupiter.api.Assertions.*;
@WebMvcTest(CalculatorController.class)
class CalculatorControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    CalculatorService controllertest;

    @Test
    public void adD() throws Exception {
        when(controllertest.add(2,3)).thenReturn(5);
        mockMvc.perform(get("/add").param("a","2").param("b","3")).andExpect(status().isOk()).andExpect(content().string("5"));

    }

    @Test
    public void substracT() throws Exception {
        when(controllertest.subtract(10,4)).thenReturn(6);
        mockMvc.perform(get("/subtract").param("a","10").param("b","4"))
                .andExpect(status().isOk())
                .andExpect(content().string("6"));
    }

    @Test
    public void multiplY() throws Exception {
        when(controllertest.multiply(7,6)).thenReturn(42);
        mockMvc.perform(get("/multiply").param("a","7").param("b","6")).andExpect(status().isOk()).andExpect(content().string("42"));

    }

    @Test
    public void divideY() throws Exception {
        when(controllertest.divide(20,4)).thenReturn(5);
        mockMvc.perform(get("/divide").param("a","20").param("b","4")).andExpect(status().isOk()).andExpect(content().string("5"));


    }


}