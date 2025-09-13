package com.gl.Consumer_ui.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

@Service
public class ApiService {

    @Autowired
    private RestTemplate restTemplate;

    private static final String USER_SERVICE = "http://USER-MICRO-SERVICE";
    private static final String SONG_SERVICE = "http://SONG-MICRO-SERVICE";
    private static final String PLAYLIST_SERVICE = "http://PLAYLIST-MICRO-SERVICE";
    private static final String NOTIFICATION_SERVICE = "http://NOTIFICATION-MICRO-SERVICE";

    // ---------- AUTH ----------
  //Auth to register
  		public Long registerUser(Map<String, Object> user) {
  	        Long response = restTemplate.postForObject("http://User-Micro-Service/auth/register", user, Long.class);
  	        return response;
  	    }

    public Map<String, Object> loginUser(Map<String, Object> request) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("username", request.get("username").toString());
        form.add("password", request.get("password").toString());

        HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(form, headers);

        ResponseEntity<Map> response = restTemplate.exchange(
                USER_SERVICE + "/auth/login",
                HttpMethod.POST,
                entity,
                Map.class
        );
        return response.getBody();
    }

    // ---------- SONG ----------
    public List<Map<String, Object>> listSongs(String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<List> response = restTemplate.exchange(
                SONG_SERVICE + "/songs",
                HttpMethod.GET,
                entity,
                List.class
        );
        return response.getBody();
    }

    // ---------- PLAYLIST ----------
    public List<Map<String, Object>> listPlaylists(Long userId, String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<List> response = restTemplate.exchange(
                PLAYLIST_SERVICE + "/playlists/user/" + userId,
                HttpMethod.GET,
                entity,
                List.class
        );
        return response.getBody();
    }

    public Map<String, Object> addPlaylist(Map<String, Object> request, String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(request, headers);

        ResponseEntity<Map> response = restTemplate.exchange(
                PLAYLIST_SERVICE + "/playlists/add",
                HttpMethod.POST,
                entity,
                Map.class
        );
        return response.getBody();
    }

    // ---------- NOTIFICATION ----------
    public List<Map<String, Object>> listNotifications(Long userId, String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<List> response = restTemplate.exchange(
                NOTIFICATION_SERVICE + "/notifications/user/" + userId,
                HttpMethod.GET,
                entity,
                List.class
        );
        return response.getBody();
    }

    public void sendNotification(Map<String, Object> body, String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        restTemplate.exchange(
                NOTIFICATION_SERVICE + "/notifications/send",
                HttpMethod.POST,
                entity,
                Void.class
        );
    }
}
