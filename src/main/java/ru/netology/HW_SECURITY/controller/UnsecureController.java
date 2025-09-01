package ru.netology.HW_SECURITY.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UnsecureController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to the unsecure area!";
    }

}
