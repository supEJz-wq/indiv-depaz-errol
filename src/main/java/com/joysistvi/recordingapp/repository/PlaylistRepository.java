package com.joysistvi.recordingapp.repository;
import java.util.List;
import com.joysistvi.recordingapp.model.Playlist;

public interface PlaylistRepository {
    List<Playlist> findALlActive();
    List<Playlist> findALlArchived();
    boolean save(Playlist playlist);
    boolean update(Playlist playlist);
    boolean deleteById(int id);
    boolean archiveById(int id);
    boolean restoreById(int id);
    List<Playlist> searchByName(String keyword);
}
