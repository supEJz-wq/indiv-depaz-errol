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
        String password = ""; // Default XAMPP password is empty
        return DriverManager.getConnection(url, user, password);
    }

    static void viewAllArtists() {
        String query = "SELECT id, name FROM artists";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement(); // Create Statement object to send SQL statement
             ResultSet res = stmnt.executeQuery(query) // Execute query and store the returned rows to resultset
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
                // RAW (Read After Write)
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

    public static void main(String[] args) {
        //viewAllArtists();
        //createArtist("Taylor Swift");
        //updateArtist(11, "Errol ");
        deleteArtist(11);
    }

}
