package com.student.calculator.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class CalculatorController {


    @GetMapping("/add")
    public String add(@RequestParam int a, @RequestParam int b) {
        int res = a+b;
        return String.valueOf(res);
    }

    @GetMapping("/subtract")
    public String subtract(@RequestParam int a, @RequestParam int b) {
        int res = a-b;
        return String.valueOf(res);
    }

    @GetMapping("/multiply")
    public String multiply(@RequestParam int a, @RequestParam int b){

        int res = a*b;
        return String.valueOf(res);
    }

    public String divide(@RequestParam int a, @RequestParam int b){
        int res = a/b;
        return String.valueOf(res);
    }



}
