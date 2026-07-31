package com.klu.mms1.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mms1")
public class MMS1Controller {

    @GetMapping("/multiply/{a}/{b}")
    public String multiply(@PathVariable int a,
                           @PathVariable int b) {
        return "MultiplicationMicroService = " + (a * b);
    }
}