package com.joysistvi.s20.activity;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {

    static Connection connect() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/recording_studio_db";
        String user = "root";
        String password = "";
        return DriverManager.getConnection(url, user, password);
    }

    static void viewAllArtists() {
        String query = "SELECT id, name FROM artists";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)
        ) {
            while (res.next()) {
                int id = res.getInt("id");
                String name = res.getString("name");
                System.out.println(id + " - " + name);
            }
        } catch (SQLException e) {
            System.out.println("View Artists Error: " + e.getMessage());
        }
    }

    static void createArtist(String name) {
        String query = "INSERT INTO artists (name) VALUES (?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)
        ) {
            prep.setString(1, name);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist " + name + " added successfully!\n");

                viewAllArtists();
            } else {
                System.out.println("\nNo artists was inserted.");
            }
        } catch (Exception e) {
            System.out.println("Create Artist Error: " + e.getMessage());
        }
    }

    // Mini-Activity
    static void updateArtist(int id, String newName) {
        String query = "UPDATE artists SET name = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)
        ) {
            prep.setString(1, newName);
            prep.setInt(2, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist ID " + id + " updated to " + newName + "!\n");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist found with ID " + id + ".");
            }
        } catch (Exception e) {
            System.out.println("Update Artist Error: " + e.getMessage());
        }
    }

    static void deleteArtist(int id) {
        String query = "DELETE FROM artists WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)
        ) {
            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist ID " + id + " deleted successfully!\n");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist found with ID " + id + ".");
            }
        } catch (Exception e) {
            System.out.println("Delete Artist Error: " + e.getMessage());
        }
    }
    // --- Artist ---

    // --- Albums ---

    public static void viewAllAlbums() {
        String query = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name "
                + "FROM albums "
                + "JOIN artists ON albums.artist_id = artists.id "
                + "WHERE albums.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query);
             ResultSet res = prep.executeQuery()) {

            if (!res.isBeforeFirst()) {
                System.out.println("\nNo active albums found.");
                return;
            }

            System.out.println("\nID | Album | Year | Artist");
            while (res.next()) {
                System.out.println(res.getInt("id") + " - "
                        + res.getString("name") + " ("
                        + res.getInt("year") + ") - "
                        + res.getString("artist_name"));
            }
        } catch (SQLException e) {
            System.out.println("View Albums Error: " + e.getMessage());
        }
    }

    static void createAlbum(String name, int year, int artistId) {
        String query = "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nAlbum " + name + " added successfully!\n");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album was inserted.");
            }
        } catch (SQLException e) {
            System.out.println("Create Album Error: " + e.getMessage());
        }
    }

    static void updateAlbum(int id, String name, int year, int artistId) {
        String query = "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);
            prep.setInt(4, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nAlbum ID " + id + " updated successfully!\n");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album found with ID " + id + ".");
            }
        } catch (SQLException e) {
            System.out.println("Update Album Error: " + e.getMessage());
        }
    }

    static void deleteAlbum(int id) {
        String query = "DELETE FROM albums WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nAlbum ID " + id + " deleted successfully!\n");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album found with ID " + id + ".");
            }
        } catch (SQLException e) {
            System.out.println("Delete Album Error: " + e.getMessage());
        }
    }

    static void searchAlbums(String keyword) {
        String query = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name "
                + "FROM albums "
                + "JOIN artists ON albums.artist_id = artists.id "
                + "WHERE albums.name LIKE ? AND albums.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet res = prep.executeQuery()) {
                if (!res.isBeforeFirst()) {
                    System.out.println("\nNo active albums found matching \"" + keyword + "\".");
                    return;
                }

                System.out.println("\nSearch Albums (\"" + keyword + "\"):");
                while (res.next()) {
                    System.out.println(res.getInt("id") + " - "
                            + res.getString("name") + " ("
                            + res.getInt("year") + ") - "
                            + res.getString("artist_name"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Search Albums Error: " + e.getMessage());
        }
    }

    static void viewArchivedAlbums() {
        String query = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name "
                + "FROM albums "
                + "JOIN artists ON albums.artist_id = artists.id "
                + "WHERE albums.is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            if (!res.isBeforeFirst()) {
                System.out.println("\nNo archived albums found.");
                return;
            }

            System.out.println("\nArchived Albums:");
            while (res.next()) {
                System.out.println(res.getInt("id") + " - "
                        + res.getString("name") + " ("
                        + res.getInt("year") + ") - "
                        + res.getString("artist_name"));
            }
        } catch (SQLException e) {
            System.out.println("View Archived Albums Error: " + e.getMessage());
        }
    }

    static void archiveAlbum(int id) {
        String query = "UPDATE albums SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nAlbum ID " + id + " archived successfully!\n");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album found with ID " + id + ".");
            }
        } catch (SQLException e) {
            System.out.println("Archive Album Error: " + e.getMessage());
        }
    }

    static void restoreAlbum(int id) {
        String query = "UPDATE albums SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nAlbum ID " + id + " restored successfully!\n");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album found with ID " + id + ".");
            }
        } catch (SQLException e) {
            System.out.println("Restore Album Error: " + e.getMessage());
        }
    }

    // --- Songs ---

    public static void viewAllSongs() {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, "
                + "songs.is_archived, albums.name AS album_name "
                + "FROM songs "
                + "JOIN albums ON songs.album_id = albums.id "
                + "WHERE songs.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query);
             ResultSet res = prep.executeQuery()) {

            if (!res.isBeforeFirst()) {
                System.out.println("\nNo active songs found.");
                return;
            }

            System.out.println("\nID | Title | Genre | Length | Archived | Album");
            while (res.next()) {
                System.out.println(res.getInt("id") + " - "
                        + res.getString("title") + " | "
                        + res.getString("genre") + " | "
                        + res.getString("length") + " | "
                        + res.getInt("is_archived") + " | "
                        + res.getString("album_name"));
            }
        } catch (SQLException e) {
            System.out.println("View Songs Error: " + e.getMessage());
        }
    }

    static void createSong(String title, String genre, String length, int albumId) {
        String query = "INSERT INTO songs (title, genre, length, album_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nSong " + title + " added successfully!\n");
                viewAllSongs();
            } else {
                System.out.println("\nNo song was inserted.");
            }
        } catch (SQLException e) {
            System.out.println("Create Song Error: " + e.getMessage());
        }
    }

    static void updateSong(int id, String title, String genre, String length, int albumId) {
        String query = "UPDATE songs SET title = ?, genre = ?, length = ?, album_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);
            prep.setInt(5, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nSong ID " + id + " updated successfully!\n");
                viewAllSongs();
            } else {
                System.out.println("\nNo song found with ID " + id + ".");
            }
        } catch (SQLException e) {
            System.out.println("Update Song Error: " + e.getMessage());
        }
    }

    static void deleteSong(int id) {
        String query = "DELETE FROM songs WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nSong ID " + id + " deleted successfully!\n");
                viewAllSongs();
            } else {
                System.out.println("\nNo song found with ID " + id + ".");
            }
        } catch (SQLException e) {
            System.out.println("Delete Song Error: " + e.getMessage());
        }
    }

    static void searchSongs(String keyword) {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, "
                + "songs.is_archived, albums.name AS album_name "
                + "FROM songs "
                + "JOIN albums ON songs.album_id = albums.id "
                + "WHERE songs.title LIKE ? AND songs.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet res = prep.executeQuery()) {
                if (!res.isBeforeFirst()) {
                    System.out.println("\nNo active songs found matching \"" + keyword + "\".");
                    return;
                }

                System.out.println("\nSearch Songs (\"" + keyword + "\"):");
                while (res.next()) {
                    System.out.println(res.getInt("id") + " - "
                            + res.getString("title") + " | "
                            + res.getString("genre") + " | "
                            + res.getString("length") + " | "
                            + res.getInt("is_archived") + " | "
                            + res.getString("album_name"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Search Songs Error: " + e.getMessage());
        }
    }

    static void viewArchivedSongs() {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, "
                + "songs.is_archived, albums.name AS album_name "
                + "FROM songs "
                + "JOIN albums ON songs.album_id = albums.id "
                + "WHERE songs.is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            if (!res.isBeforeFirst()) {
                System.out.println("\nNo archived songs found.");
                return;
            }

            System.out.println("\nArchived Songs:");
            while (res.next()) {
                System.out.println(res.getInt("id") + " - "
                        + res.getString("title") + " | "
                        + res.getString("genre") + " | "
                        + res.getString("length") + " | "
                        + res.getInt("is_archived") + " | "
                        + res.getString("album_name"));
            }
        } catch (SQLException e) {
            System.out.println("View Archived Songs Error: " + e.getMessage());
        }
    }

    static void archiveSong(int id) {
        String query = "UPDATE songs SET is_archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nSong ID " + id + " archived successfully!\n");
                viewAllSongs();
            } else {
                System.out.println("\nNo song found with ID " + id + ".");
            }
        } catch (SQLException e) {
            System.out.println("Archive Song Error: " + e.getMessage());
        }
    }

    static void restoreSong(int id) {
        String query = "UPDATE songs SET is_archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("\nSong ID " + id + " restored successfully!\n");
                viewAllSongs();
            } else {
                System.out.println("\nNo song found with ID " + id + ".");
            }
        } catch (SQLException e) {
            System.out.println("Restore Song Error: " + e.getMessage());
        }
    }

    //main
    public static void main(String[] args) {
        //viewAllArtists();
        //createArtist("Taylor Swift");
        //updateArtist(11, "Errol ");
       // deleteArtist(11);

        //viewAllAlbums();
        //viewAllSongs();
        //viewArchivedAlbums();
        //viewArchivedSongs();

        // searchAlbums("Ben");
        // searchSongs("Harana");

       // archiveAlbum(11);
       // archiveAlbum(12);
       // archiveAlbum(13);
       // archiveAlbum(14);
       // archiveAlbum(15);

         //restoreAlbum(15);

        //archiveSong(11);
        //archiveSong(12);
        //archiveSong(13);


        //restoreSong(11);
        //createAlbum("Kaya", 2026, 1);
        //updateAlbum(1, "DePazPogi", 2026, 1);
        //createSong("Kayani", "Pop", "3:45", 6);
        // updateSong(1, "DePazPogi", "Pop", "3:50", 6);
        // deleteSong(5);
       // deleteAlbum(5);
    }

}
