package com.gl.Consumer_ui.controller;

import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.gl.Consumer_ui.service.ApiService;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private ApiService apiService;

    
    @GetMapping("/register")
    public String showRegisterPage() {
        return "register"; 
    }
    
    @GetMapping("/songs")
    public String showSongPage()
    {
    	return "songs";
    }

    
    @PostMapping("/register")
    public String registerUser(@RequestParam String username, @RequestParam String password, @RequestParam String email,
                               @RequestParam String phonenumber) {
	
        
        Map<String, Object> request = Map.of(
                "username", username,
                "password", password,
                "email", email,
                "phoneNumber", phonenumber
        );
        
       apiService.registerUser(request);
       
       
       
       
        return "redirect:/auth/login";
	
	 
        
 }

    
    @GetMapping("/login")
    public String showLoginPage() {
        return "login"; 
    }

   
    @PostMapping("/login")
    public String loginUser(@RequestParam String username,
                            @RequestParam String password,
                            HttpSession session) {
        try {
            Map<String, Object> body = new HashMap<>();
            body.put("username", username);
            body.put("password", password);

            Map<String, Object> response = apiService.loginUser(body);
           

            if (response != null && response.containsKey("token")) {
                session.setAttribute("token", response.get("token"));
                session.setAttribute("userId", response.get("userId"));
                session.setAttribute("username", username);
                return "redirect:/songs"; 
            } else {
                return "redirect:/auth/login?error=true";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/auth/login?error=true";
        }
    }

    
    @RequestMapping("/logout")
    public String logoutUser(HttpSession session) {
        session.invalidate();
        return "redirect:/auth/login";
    }
}

