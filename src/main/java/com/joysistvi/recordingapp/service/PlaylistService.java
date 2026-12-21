package com.joysistvi.recordingapp.service;
import java.util.List;
import com.joysistvi.recordingapp.model.Playlist;

public interface PlaylistService {
    List<Playlist> getAllActivePlaylists();
    List<Playlist> getAllArchivedPlaylists();
    boolean createPlaylist(String name, int userId);
    boolean updatePlaylist(int id , String name, int userId);
    boolean deletePlaylist(int id);
    boolean archivePlaylist(int id);
    boolean restorePlaylist(int id);
    List<Playlist> searchPlaylists(String keyword);
}
