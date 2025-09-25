package com.example.jules.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
public class TestController {

    @GetMapping("/test/random")
    public int randomNumber() {
        return new Random().nextInt();
    }
}