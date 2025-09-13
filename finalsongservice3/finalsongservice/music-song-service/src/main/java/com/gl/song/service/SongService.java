package com.gl.song.service;

import com.gl.song.model.Song;
import com.gl.song.repository.SongRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SongService {

    private final SongRepository repo;

    public SongService(SongRepository repo) {
        this.repo = repo;
    }

    public Song addSong(Song song) {
        return repo.save(song);
    }

    public List<Song> getAllSongs() {
        return repo.findAll();
    }

    public Song getSongById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Song not found"));
    }

    public Song updateSong(Long id, Song updated) {
        return repo.findById(id).map(s -> {
            s.setTitle(updated.getTitle());
            s.setUploadDate(updated.getUploadDate());
            s.setStatus(updated.getStatus());
            s.setMusicDirector(updated.getMusicDirector());
            s.setAlbum(updated.getAlbum());
            s.setArtist(updated.getArtist());
            return repo.save(s);
        }).orElseThrow(() -> new RuntimeException("Song not found"));
    }

    public void deleteSong(Long id) {
        repo.deleteById(id);
    }
}
