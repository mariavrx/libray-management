package com.project.library.library_management.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
        // resolves to src/main/resources/templates/login.html
        return "login";
    }
}
