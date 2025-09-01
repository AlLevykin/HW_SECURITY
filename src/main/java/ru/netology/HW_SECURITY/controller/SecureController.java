package ru.netology.HW_SECURITY.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class SecureController {

    @GetMapping("/")
    String getAll() { return "Список пользователей"; }

    @GetMapping("/{id}")
    public String getUser(@PathVariable("id") String id) {
        return "Пользователь с id: " + id;
    }

}
