package com.gl.Consumer_ui.controller;



import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(HttpSession session) {
        
        if (session.getAttribute("username") == null) {
            return "redirect:/auth/login";
        }
        
        return "login";
    }
}
