package com.gl.Playlist.Repository;




import org.springframework.data.jpa.repository.JpaRepository;

import com.gl.Playlist.Model.Playlist;

import java.util.List;

public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
    List<Playlist> findByUserId(Long userId);
}
