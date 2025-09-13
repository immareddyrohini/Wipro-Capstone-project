package com.gl.Consumer_ui.controller;



import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.gl.Consumer_ui.service.ApiService;

@Controller
public class NotificationController {

    private final ApiService apiService;

    public NotificationController(ApiService apiService) { this.apiService = apiService; }

    @GetMapping("/notifications")
    public String listNotifications(Model model, HttpSession session) {
        String token = (String) session.getAttribute("token");
        if (token == null) return "redirect:/auth/login";
        Long userId = (Long) session.getAttribute("userId");
        model.addAttribute("notifications", apiService.listNotifications(userId, token));
        return "notifications";
    }
}
