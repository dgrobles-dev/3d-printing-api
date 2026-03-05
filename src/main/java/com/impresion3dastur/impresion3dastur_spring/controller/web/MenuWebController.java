package com.impresion3dastur.impresion3dastur_spring.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MenuWebController {

    @GetMapping("/menu")
    public String mostrarMenu() {
        return "menu"; // Nombre de la plantilla Thymeleaf: menu.html
    }
    @GetMapping("/login")
    public String showLoginForm() {
        return "login"; // Nombre del archivo HTML: login.html
    }
}
