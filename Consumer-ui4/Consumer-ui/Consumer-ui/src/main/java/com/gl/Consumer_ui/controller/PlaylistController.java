package com.gl.Consumer_ui.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import com.gl.Consumer_ui.service.ApiService;

import java.util.List;
import java.util.Map;

@Controller
public class PlaylistController {
	@Autowired
	RestTemplate restTemplate;

    private final ApiService apiService;

    public PlaylistController(ApiService apiService) {
        this.apiService = apiService;
    }
    
    
    @GetMapping("/myplaylist")
    public String getAllPlaylists(Model model) {
    	List<?> Playlist = restTemplate.getForObject("http://PLAYLIST-MICRO-SERVICE/playlists",List.class);
    	model.addAttribute("playlist",Playlist);
    	return "playlist";
    			
    }

    @GetMapping("/playlists")
    public String listPlaylists(Model model, HttpSession session) {
        String token = (String) session.getAttribute("token");
        if (token == null) return "redirect:/auth/login";
        Long userId = (Long) session.getAttribute("userId");
        model.addAttribute("playlists", apiService.listPlaylists(userId, token));
        return "playlists";
    }

    @PostMapping("/playlists/add")
    public String createPlaylist(@RequestParam String name,
                                 @RequestParam String description,
                                 HttpSession session) {
        String token = (String) session.getAttribute("token");
        if (token == null) return "redirect:/auth/login";
        Long userId = (Long) session.getAttribute("userId");

        apiService.addPlaylist(Map.of(
                "name", name,
                "description", description,
                "userId", userId
        ), token);

        return "redirect:/playlists";
    }
}
