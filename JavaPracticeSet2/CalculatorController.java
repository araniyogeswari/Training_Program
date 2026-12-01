
package com.example.welcomeapi;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class CalculatorController {

    @GetMapping("/calculator/add")
    public String add(
            @RequestParam int a,
            @RequestParam int b) {

        int sum = a + b;

        return "Sum: " + sum;
    }

    @GetMapping("/calculator/multiply")
    public String multiply(
            @RequestParam int a,
            @RequestParam int b) {

        int product = a * b;

        return "Product: " + product;
    }
}
