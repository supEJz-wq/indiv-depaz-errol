package com.joysistvi.recordingapp;

import com.joysistvi.recordingapp.cliview.AlbumView;
import com.joysistvi.recordingapp.cliview.ArtistView;
import com.joysistvi.recordingapp.cliview.AuthView;
import com.joysistvi.recordingapp.cliview.PlaylistView;
import com.joysistvi.recordingapp.cliview.SongView;
import com.joysistvi.recordingapp.cliview.UserView;
import com.joysistvi.recordingapp.config.ConsoleUtil;
import com.joysistvi.recordingapp.config.DbConnection;
import com.joysistvi.recordingapp.model.User;
import com.joysistvi.recordingapp.repository.AlbumRepository;
import com.joysistvi.recordingapp.repository.AlbumRepositoryImpl;
import com.joysistvi.recordingapp.repository.ArtistRepository;
import com.joysistvi.recordingapp.repository.ArtistRepositoryImpl;
import com.joysistvi.recordingapp.repository.PlaylistRepository;
import com.joysistvi.recordingapp.repository.PlaylistRepositoryImpl;
import com.joysistvi.recordingapp.repository.SongRepository;
import com.joysistvi.recordingapp.repository.SongRepositoryImpl;
import com.joysistvi.recordingapp.repository.UserRepository;
import com.joysistvi.recordingapp.repository.UserRepositoryImpl;
import com.joysistvi.recordingapp.service.AlbumService;
import com.joysistvi.recordingapp.service.AlbumServiceImpl;
import com.joysistvi.recordingapp.service.ArtistService;
import com.joysistvi.recordingapp.service.ArtistServiceImpl;
import com.joysistvi.recordingapp.service.PlaylistService;
import com.joysistvi.recordingapp.service.PlaylistServiceImpl;
import com.joysistvi.recordingapp.service.SongService;
import com.joysistvi.recordingapp.service.SongServiceImpl;
import com.joysistvi.recordingapp.service.UserService;
import com.joysistvi.recordingapp.service.UserServiceImpl;
import java.util.Scanner;

public class App {

    private final ArtistView artistView;
    private final AlbumView albumView;
    private final SongView songView;
    private final PlaylistView playlistView;
    private final UserView userView;
    private final AuthView authView;
    private final Scanner scanner;

    public App(ArtistView artistView, AlbumView albumView, SongView songView,
               PlaylistView playlistView, UserView userView, AuthView authView, Scanner scanner) {
        this.artistView = artistView;
        this.albumView = albumView;
        this.songView = songView;
        this.playlistView = playlistView;
        this.userView = userView;
        this.authView = authView;
        this.scanner = scanner;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DbConnection dbConnection = new DbConnection();

        // User wiring: Repository -> Service -> Auth/User Views
        UserRepository userRepository = new UserRepositoryImpl(dbConnection);
        UserService userService = new UserServiceImpl(userRepository);
        AuthView authView = new AuthView(userService, scanner);
        UserView userView = new UserView(userService, scanner);

        // Artist wiring: Repository -> Service -> View
        ArtistRepository artistRepository = new ArtistRepositoryImpl(dbConnection);
        ArtistService artistService = new ArtistServiceImpl(artistRepository);
        ArtistView artistView = new ArtistView(artistService, scanner);

        // Album wiring: Repository -> Service -> View
        AlbumRepository albumRepository = new AlbumRepositoryImpl(dbConnection);
        AlbumService albumService = new AlbumServiceImpl(albumRepository, artistRepository);
        AlbumView albumView = new AlbumView(albumService, scanner);

        // Song wiring: Repository -> Service -> View
        SongRepository songRepository = new SongRepositoryImpl(dbConnection);
        SongService songService = new SongServiceImpl(songRepository, albumRepository);
        SongView songView = new SongView(songService, scanner);

        // Playlist wiring: Repository -> Service -> View
        PlaylistRepository playlistRepository = new PlaylistRepositoryImpl(dbConnection);
        PlaylistService playlistService = new PlaylistServiceImpl(playlistRepository);
        PlaylistView playlistView = new PlaylistView(playlistService, scanner);

        App app = new App(artistView, albumView, songView, playlistView, userView, authView, scanner);
        app.run();

        System.out.println("Exit. Goodbye!");
        scanner.close();
    }

    // Logout returns here: the app only terminates when Exit is chosen
    // on the authentication menu (handleAuthMenu returns null).
    private void run() {
        while (true) {
            User currentUser = authView.handleAuthMenu();
            if (currentUser == null) {
                return;
            }
            dashboard(currentUser);
        }
    }

    private void dashboard(User currentUser) {
        while (true) {
            ConsoleUtil.clearScreen();
            System.out.println("\n=== RECORDING APP DASHBOARD ===");
            System.out.println("Logged in as " + currentUser.getUsername() + " (" + currentUser.getRole() + ")");
            System.out.println("1. Song Management");
            System.out.println("2. Artist Management");
            System.out.println("3. Album Management");
            System.out.println("4. Playlist Management");
            System.out.println("5. Users Management");
            System.out.println("0. Logout");

            int choice = promptForInt("Choice: ");
            switch (choice) {
                case 1 -> songView.handleMenu();
                case 2 -> artistView.handleMenu();
                case 3 -> albumView.handleMenu();
                case 4 -> playlistView.handleMenu();
                case 5 -> {
                    if ("ADMIN".equalsIgnoreCase(currentUser.getRole())) {
                        userView.handleMenu();
                    } else {
                        System.out.println("Access denied: Users Management is available to ADMIN accounts only.");
                    }
                }
                case 0 -> {
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private int promptForInt(String promptMessage) {
        while (true) {
            System.out.print(promptMessage);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}

/*
===============================================================================
                             Build &  Wiring Order (Bottom-Up)
===============================================================================

    Model
    |
    v
    Repository
     |
     v
    Service
     |
     v
    View
     |
     v
    Main Application (App)

    */
