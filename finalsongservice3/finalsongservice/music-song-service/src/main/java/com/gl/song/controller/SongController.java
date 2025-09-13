package com.gl.song.controller;

import com.gl.song.model.Song;
import com.gl.song.service.SongService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/songs")
public class SongController {

    private final SongService service;

    public SongController(SongService service) {
        this.service = service;
    }

    @PostMapping
    public Song addSong(@RequestBody Song song) {
        return service.addSong(song);
    }

    @GetMapping
    public List<Song> getAllSongs() {
        return service.getAllSongs();
    }

    @GetMapping("/{id}")
    public Song getSongById(@PathVariable Long id) {
        return service.getSongById(id);
    }

    @PutMapping("/{id}")
    public Song updateSong(@PathVariable Long id, @RequestBody Song updated) {
        return service.updateSong(id, updated);
    }

    @DeleteMapping("/{id}")
    public String deleteSong(@PathVariable Long id) {
        service.deleteSong(id);
        return "Song deleted successfully";
    }
}
