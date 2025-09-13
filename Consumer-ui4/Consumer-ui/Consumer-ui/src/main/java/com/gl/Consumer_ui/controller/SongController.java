package com.gl.Consumer_ui.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.gl.Consumer_ui.service.ApiService;

@Controller
public class SongController {

    private final ApiService apiService;

    public SongController(ApiService apiService) {
        this.apiService = apiService;
    }

    @GetMapping("/songs")
    public String listSongs(Model model, HttpSession session) {
        String token = (String) session.getAttribute("token");
        if (token == null) {
            return "redirect:/auth/login";
        }
        model.addAttribute("songs", apiService.listSongs(token)); // ✅ fixed
        model.addAttribute("username", session.getAttribute("username"));
        model.addAttribute("role", session.getAttribute("role"));
        return "songs";
    }
}
