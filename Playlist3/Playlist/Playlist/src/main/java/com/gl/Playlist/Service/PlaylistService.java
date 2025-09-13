package com.gl.Playlist.Service;

import org.springframework.stereotype.Service;

import com.gl.Playlist.Model.Playlist;
import com.gl.Playlist.Repository.PlaylistRepository;



import java.util.List;

@Service
public class PlaylistService {
    private final PlaylistRepository repo;

    public PlaylistService(PlaylistRepository repo) {
        this.repo = repo;
    }

    public Playlist createPlaylist(Playlist playlist) {
        return repo.save(playlist);
    }

    public List<Playlist> getAllPlaylists() {
        return repo.findAll();
    }

    public Playlist getPlaylistById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Playlist not found"));
    }

    public List<Playlist> getPlaylistsByUser(Long userId) {
        return repo.findByUserId(userId);
    }

    public Playlist updatePlaylist(Long id, Playlist updated) {
        return repo.findById(id).map(p -> {
            p.setName(updated.getName());
            p.setDescription(updated.getDescription());
            p.setSongIds(updated.getSongIds());
            return repo.save(p);
        }).orElseThrow(() -> new RuntimeException("Playlist not found"));
    }

    public void deletePlaylist(Long id) {
        repo.deleteById(id);
    }
}
