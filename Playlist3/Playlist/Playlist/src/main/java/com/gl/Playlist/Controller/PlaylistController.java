package com.gl.Playlist.Controller;


import org.springframework.web.bind.annotation.*;

import com.gl.Playlist.Model.Playlist;
import com.gl.Playlist.Service.PlaylistService;

import java.util.List;

@RestController
@RequestMapping("/playlists")
public class PlaylistController {
    private final PlaylistService service;

    public PlaylistController(PlaylistService service) {
        this.service = service;
    }

    @PostMapping
    public Playlist createPlaylist(@RequestBody Playlist playlist) {
        return service.createPlaylist(playlist);
    }

    @GetMapping
    public List<Playlist> getAllPlaylists() {
        return service.getAllPlaylists();
    }

    @GetMapping("/{id}")
    public Playlist getPlaylistById(@PathVariable Long id) {
        return service.getPlaylistById(id);
    }

    @GetMapping("/user/{userId}")
    public List<Playlist> getPlaylistsByUser(@PathVariable Long userId) {
        return service.getPlaylistsByUser(userId);
    }

    @PutMapping("/{id}")
    public Playlist updatePlaylist(@PathVariable Long id, @RequestBody Playlist updated) {
        return service.updatePlaylist(id, updated);
    }

    @DeleteMapping("/{id}")
    public String deletePlaylist(@PathVariable Long id) {
        service.deletePlaylist(id);
        return "Playlist deleted successfully";
    }
}
