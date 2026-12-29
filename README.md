# Recording Studio App

A console-based Java application for managing a recording studio catalog:
artists, albums, songs, playlists, and user accounts — with login/register
authentication, role-based access (ADMIN vs USER), CRUD operations, search,
and soft-delete (archive / restore).

## Overview

The app lets registered users browse and manage the studio catalog from the
terminal. Guests must log in (or register) first; logging out returns to the
authentication menu instead of closing the app, and the program only exits
when **Exit** is chosen on the authentication menu.

### Features

- **Authentication** — Register (BCrypt-hashed passwords), Login, Logout.
- **RBAC (role-based access control)**
  - `USER` — manage Artists, Albums, Songs, and Playlists.
  - `ADMIN` — everything a USER can do, plus **Users Management**
    (view all users, create users with a chosen role, update
    username/email/role, delete users).
  - A non-admin choosing menu option 5 is denied with a clear message.
- **CRUD** for Artist, Album, Song, Playlist, and User (admin).
- **Search** by name/title/keyword for artists, albums, songs, and playlists.
- **Soft delete** — archive and restore records (`is_archived` flag);
  permanent delete is also available.
- **Playlist management** — playlists store an owner (`user_id`) and display
  the owner's username via a join with `users`. (Playlist-to-song junction
  operations are outside this activity.)
- **Stable console UI** — aligned tables (`printf`, fixed widths with `...`
  truncation), `clearScreen()` between major menu transitions, and friendly
  confirmation/error messages after every action.

### Use Cases

- A **studio staff user** registers, logs in, and maintains the catalog
  (e.g., add an artist, link their albums and songs, archive an old album).
- An **admin** additionally administers accounts (create/promote/delete
  users) from Users Management.
- A **guest** who enters invalid input (letters in numeric prompts, blank
  names, non-existent IDs, empty searches) gets a validation message and
  stays in the app — no crashes.

### Sample Usage

```
=== RECORDING STUDIO ===
--- Authentication ---
1. Login
2. Register
0. Exit
Choose an option: 1
Enter username: admin_studio
Enter password: ********
Welcome, admin_studio (ADMIN)!

=== RECORDING APP DASHBOARD ===
Logged in as admin_studio (ADMIN)
1. Song Management
2. Artist Management
3. Album Management
4. Playlist Management
5. Users Management
0. Logout
```

Demo ADMIN account (from `schema.sql` seed data): **`admin_studio` / `password`**.
Register your own account in the app to get a `USER` account.

## Tech Stack & Structure

### Tech Stack

- **Java 17**, **Maven** (`pom.xml`)
- **MySQL / MariaDB** via JDBC (`mysql-connector-j`), prepared statements
- **jBCrypt** (`org.mindrot:jbcrypt`) for password hashing
- Runs in **IntelliJ IDEA** or any terminal

### Architecture

Classic layered architecture, wired bottom-up by constructor injection:

```
DbConnection -> Repository -> Service -> CLI View -> App
App -> CLI View -> Service -> Repository -> Database
```

- `App` only creates the dependencies (one shared `Scanner`, one
  `DbConnection`) and navigates menus. It holds no SQL or validation rules.
- **Views** (`cliview`) handle keyboard input and display only.
- **Services** (`service`) handle business validation and delegate to
  repositories.
- **Repositories** (`repository`) handle all SQL via `PreparedStatement`
  with `?` placeholders and try-with-resources.
- **Models** (`model`) are plain classes with private fields, constructors,
  getters, and setters.
- Authentication flow: `App.run()` shows the auth menu; a successful login
  opens the dashboard; **Logout** returns to the auth menu; **Exit** (on the
  auth menu only) terminates the app.

### Project Structure

```
indiv-depaz-erroljay/
|-- pom.xml
|-- schema.sql                  <- database creation + seed data (repo root)
|-- README.md
`-- src/main/java/com/joysistvi/recordingapp/
    |-- App.java                <- main entry point
    |-- config/
    |   |-- DbConnection.java   <- JDBC connection factory
    |   `-- ConsoleUtil.java    <- clearScreen() helper
    |-- model/                  <- Artist, Album, Song, Playlist, User
    |-- repository/             <- Artist/Album/Song/Playlist/User
    |                              Repository + RepositoryImpl pairs
    |-- service/                <- Artist/Album/Song/Playlist/User
    |                              Service + ServiceImpl pairs
    `-- cliview/                <- AuthView, ArtistView, AlbumView,
                                   SongView, PlaylistView, UserView
```

### Database Design

Database name: **`recording_studio_db`** (set in `config/DbConnection.java`).
Import **`schema.sql`** (repository root) to recreate it, tables, and seed data.

| Table | Columns (key ones) | Notes |
|---|---|---|
| `artists` | `id`, `name`, `is_archived` | Soft delete via `is_archived` |
| `albums` | `id`, `name`, `year`, `artist_id` (FK → artists), `is_archived` | Listings join the artist name |
| `songs` | `id`, `title`, `genre`, `length` (e.g. `3:45`), `album_id` (FK → albums), `is_archived` | Listings join the album name |
| `playlists` | `id`, `name`, `date_created`, `user_id` (FK → users), `is_archived` | Listings join the owner's username |
| `users` | `id`, `username` (unique), `password` (BCrypt hash), `email` (unique), `role` (`ADMIN`/`USER`), `created_at` | No archive flag; admin deletes are permanent |

Active rows have `is_archived = 0`; archived rows have `is_archived = 1`.

## Setup, Usage & Notes

### Getting Started

1. Start your local MySQL/MariaDB server (e.g., XAMPP → MySQL **Start**).
2. Create the database and seed data:

   ```bash
   mysql -u root -p < schema.sql
   ```

   Or in phpMyAdmin: create/import via the **Import** tab using `schema.sql`.
3. If your database credentials differ, edit `config/DbConnection.java`
   (URL, username, password). Defaults: `jdbc:mysql://localhost:3306/recording_studio_db`, user `root`, empty password.
4. Open the project in IntelliJ IDEA and let Maven reload `pom.xml`.

### Running the App

- **IDE:** run `com.joysistvi.recordingapp.App` (`main` method).
- **Terminal (after `mvn compile`):**

  ```bash
  java -cp target/classes;<mysql-connector-j jar>;<jbcrypt jar> com.joysistvi.recordingapp.App
  ```

  On Windows PowerShell, use `;` as the classpath separator as shown above.

Then: Register or log in as `admin_studio` / `password`, use the dashboard
menus, and choose **Logout (0)** to return to the authentication menu or
**Exit (0)** on the authentication menu to quit.

### Design Decisions

- **Validation lives in the service layer** (blank names/keywords, invalid
  years 1900–2100, non-positive IDs, album→artist and song→album existence);
  invalid input is rejected before any repository write.
- **All SQL uses `PreparedStatement`**, row-count checks for writes, and
  `SQLException` handling in repositories, so the app never crashes on
  database errors.
- **Passwords are BCrypt-hashed** in the service layer; login verification
  also accepts the seeded `$2b$` hashes (normalized to `$2a$` for jBCrypt 0.4).
- **Soft delete first:** archive/restore toggles `is_archived`; permanent
  delete is a separate, explicit action.
- **One `Scanner` and one `DbConnection`** are shared across all views.
- **Tables** use fixed-width `printf` columns with a `truncate()` helper so
  long names never break alignment.
- Current `playlists.user_id` is `UNIQUE` in the seed schema (one playlist
  per user). Remove that unique constraint in phpMyAdmin if users must own
  multiple playlists.

### Learning Path (3-Day Plan)

1. **Day 1 — Foundation:** project structure, `DbConnection`, Artist
   model/repository/service/view, first CRUD + archive/restore cycle.
2. **Day 2 — Catalog:** Album and Song with joins (artist/album names),
   service validation, search, and cross-entity existence checks.
3. **Day 3 — Playlists, Auth & Polish:** Playlist entity, User management,
   login/register with BCrypt and ADMIN/USER roles, `clearScreen()`,
   aligned tables, README, schema export, and GitHub submission.

### Troubleshooting

- **"Can't connect / Communications link failure"** — MySQL is not running.
  Start it (XAMPP control panel → MySQL Start) and retry.
- **"Unknown database 'recording_studio_db'"** — import `schema.sql` (above).
- **Access denied for user** — fix username/password in `DbConnection.java`.
- **Missing `is_archived` column** — add it in phpMyAdmin as
  `is_archived tinyint(1) NOT NULL DEFAULT 0` (already present in `schema.sql`;
  never run `ALTER TABLE` from the app).
- **Login always fails for seeded accounts** — only `admin_studio` / `password`
  is a guaranteed demo login; register a fresh account for normal use.
- **Maven download errors** — reload the Maven project / run `mvn -U compile`
  with an internet connection.

## Author

**Errol Jay Depaz** — Recording Studio App (B526).
Repository: https://github.com/supEJz-wq/indiv-depaz-errol
