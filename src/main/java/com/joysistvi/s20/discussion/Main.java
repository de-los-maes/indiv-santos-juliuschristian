package com.joysistvi.s20.discussion;

import java.sql.*;

public class Main {
    static final String URL = "jdbc:mysql://localhost:3306/studio_db";
    static final String USERNAME = "root";
    static final String PASSWORD = "";

    public static void main(String[] args) {
        viewAllAlbums();
        viewAllSongs();
        viewAllArchivedAlbums();
        viewAllArchivedSongs();

        // viewAlbumById(1);
        // viewSongById(1);
        // searchAlbums("Ben");
        // searchSongs("Harana");
        // archiveAlbum(6);
        // restoreAlbum(6);
        // archiveSong(21);
        // restoreSong(21);
        // createAlbum("Test Album", 2026, 1);
        // updateAlbum(6, "Updated Album", 2026, 1);
        // createSong("Test Song", "Pop", "3:45", 6);
        // updateSong(21, "Updated Song", "Pop", "3:50", 6);
        // deleteSong(21);
        // deleteAlbum(6);
    }

    static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    static void viewAllAlbums() {
        String query = """
                SELECT albums.id, albums.name, albums.year, artists.name AS artist_name
                FROM albums
                JOIN artists ON albums.artist_id = artists.id
                WHERE albums.is_archived = 0
                ORDER BY albums.id
                """;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet res = stmt.executeQuery(query)) {

            System.out.println("\n---- Active Albums ----");
            System.out.printf("%-4s %-25s %-6s %-20s%n", "ID", "Name", "Year", "Artist");

            boolean hasRows = false;
            while (res.next()) {
                hasRows = true;
                System.out.printf("%-4d %-25s %-6d %-20s%n",
                        res.getInt("id"),
                        res.getString("name"),
                        res.getInt("year"),
                        res.getString("artist_name"));
            }
            if (!hasRows) {
                System.out.println("No active albums found.");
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

            int rows = prep.executeUpdate();
            if (rows > 0) {
                System.out.println("\nAlbum \"" + name + "\" added successfully!");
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

            int rows = prep.executeUpdate();
            if (rows > 0) {
                System.out.println("\nAlbum ID " + id + " updated successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nAlbum ID " + id + " was not found; no album was updated.");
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

            int rows = prep.executeUpdate();
            if (rows > 0) {
                System.out.println("\nAlbum ID " + id + " deleted successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nAlbum ID " + id + " was not found; no album was deleted.");
            }
        } catch (SQLException e) {
            System.out.println("Delete Album Error (check if songs still reference this album): " + e.getMessage());
        }
    }

    static void searchAlbums(String keyword) {
        String query = """
                SELECT albums.id, albums.name, albums.year, artists.name AS artist_name
                FROM albums
                JOIN artists ON albums.artist_id = artists.id
                WHERE albums.name LIKE ? AND albums.is_archived = 0
                ORDER BY albums.id
                """;

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n---- Album Search Result ----");
                System.out.printf("%-4s %-25s %-6s %-20s%n", "ID", "Name", "Year", "Artist");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    System.out.printf("%-4d %-25s %-6d %-20s%n",
                            res.getInt("id"),
                            res.getString("name"),
                            res.getInt("year"),
                            res.getString("artist_name"));
                }
                if (!hasRows) {
                    System.out.println("No matching active albums found.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Search Albums Error: " + e.getMessage());
        }
    }

    static void viewAllArchivedAlbums() {
        String query = """
                SELECT albums.id, albums.name, albums.year, artists.name AS artist_name
                FROM albums
                JOIN artists ON albums.artist_id = artists.id
                WHERE albums.is_archived = 1
                ORDER BY albums.id
                """;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet res = stmt.executeQuery(query)) {

            System.out.println("\n---- Archived Albums ----");
            System.out.printf("%-4s %-25s %-6s %-20s%n", "ID", "Name", "Year", "Artist");

            boolean hasRows = false;
            while (res.next()) {
                hasRows = true;
                System.out.printf("%-4d %-25s %-6d %-20s%n",
                        res.getInt("id"),
                        res.getString("name"),
                        res.getInt("year"),
                        res.getString("artist_name"));
            }
            if (!hasRows) {
                System.out.println("No archived albums found.");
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

            int rows = prep.executeUpdate();
            if (rows > 0) {
                System.out.println("\nAlbum ID " + id + " archived!");
                viewAllAlbums();
            } else {
                System.out.println("\nAlbum ID " + id + " was not found; no album was archived.");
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

            int rows = prep.executeUpdate();
            if (rows > 0) {
                System.out.println("\nAlbum ID " + id + " restored!");
                viewAllAlbums();
            } else {
                System.out.println("\nAlbum ID " + id + " was not found; no album was restored.");
            }
        } catch (SQLException e) {
            System.out.println("Restore Album Error: " + e.getMessage());
        }
    }

    static void viewAlbumById(int id) {
        String query = """
                SELECT albums.id, albums.name, albums.year, albums.is_archived, artists.name AS artist_name
                FROM albums
                JOIN artists ON albums.artist_id = artists.id
                WHERE albums.id = ?
                """;

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            try (ResultSet res = prep.executeQuery()) {
                if (res.next()) {
                    System.out.printf("%nAlbum #%d: %s (%d) | Artist: %s | Archived: %d%n",
                            res.getInt("id"),
                            res.getString("name"),
                            res.getInt("year"),
                            res.getString("artist_name"),
                            res.getInt("is_archived"));
                } else {
                    System.out.println("\nAlbum ID " + id + " not found.");
                }
            }
        } catch (SQLException e) {
            System.out.println("View Album By ID Error: " + e.getMessage());
        }
    }


    static void viewAllSongs() {
        String query = """
                SELECT songs.id, songs.title, songs.genre, songs.length,
                       songs.is_archived, albums.name AS album_name
                FROM songs
                JOIN albums ON songs.album_id = albums.id
                WHERE songs.is_archived = 0
                ORDER BY songs.id
                """;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet res = stmt.executeQuery(query)) {

            System.out.println("\n---- Active Songs ----");
            System.out.printf("%-4s %-22s %-14s %-8s %-10s %-20s%n",
                    "ID", "Title", "Genre", "Length", "Archived", "Album");

            boolean hasRows = false;
            while (res.next()) {
                hasRows = true;
                System.out.printf("%-4d %-22s %-14s %-8s %-10d %-20s%n",
                        res.getInt("id"),
                        res.getString("title"),
                        res.getString("genre"),
                        res.getString("length"),
                        res.getInt("is_archived"),
                        res.getString("album_name"));
            }
            if (!hasRows) {
                System.out.println("No active songs found.");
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

            int rows = prep.executeUpdate();
            if (rows > 0) {
                System.out.println("\nSong \"" + title + "\" added successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo song was inserted.");
            }
        } catch (SQLException e) {
            System.out.println("Create Song Error: " + e.getMessage());
        }
    }

    static void updateSong(int id, String title, String genre, String length, int albumId) {
        String query = """
                UPDATE songs
                SET title = ?, genre = ?, length = ?, album_id = ?
                WHERE id = ?
                """;

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);
            prep.setInt(5, id);

            int rows = prep.executeUpdate();
            if (rows > 0) {
                System.out.println("\nSong ID " + id + " updated successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nSong ID " + id + " was not found; no song was updated.");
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

            int rows = prep.executeUpdate();
            if (rows > 0) {
                System.out.println("\nSong ID " + id + " deleted successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nSong ID " + id + " was not found; no song was deleted.");
            }
        } catch (SQLException e) {
            System.out.println("Delete Song Error: " + e.getMessage());
        }
    }

    static void searchSongs(String keyword) {
        String query = """
                SELECT songs.id, songs.title, songs.genre, songs.length,
                       songs.is_archived, albums.name AS album_name
                FROM songs
                JOIN albums ON songs.album_id = albums.id
                WHERE songs.title LIKE ? AND songs.is_archived = 0
                ORDER BY songs.id
                """;

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n---- Song Search Result ----");
                System.out.printf("%-4s %-22s %-14s %-8s %-10s %-20s%n",
                        "ID", "Title", "Genre", "Length", "Archived", "Album");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    System.out.printf("%-4d %-22s %-14s %-8s %-10d %-20s%n",
                            res.getInt("id"),
                            res.getString("title"),
                            res.getString("genre"),
                            res.getString("length"),
                            res.getInt("is_archived"),
                            res.getString("album_name"));
                }
                if (!hasRows) {
                    System.out.println("No matching active songs found.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Search Songs Error: " + e.getMessage());
        }
    }

    static void viewAllArchivedSongs() {
        String query = """
                SELECT songs.id, songs.title, songs.genre, songs.length,
                       songs.is_archived, albums.name AS album_name
                FROM songs
                JOIN albums ON songs.album_id = albums.id
                WHERE songs.is_archived = 1
                ORDER BY songs.id
                """;

        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet res = stmt.executeQuery(query)) {

            System.out.println("\n---- Archived Songs ----");
            System.out.printf("%-4s %-22s %-14s %-8s %-10s %-20s%n",
                    "ID", "Title", "Genre", "Length", "Archived", "Album");

            boolean hasRows = false;
            while (res.next()) {
                hasRows = true;
                System.out.printf("%-4d %-22s %-14s %-8s %-10d %-20s%n",
                        res.getInt("id"),
                        res.getString("title"),
                        res.getString("genre"),
                        res.getString("length"),
                        res.getInt("is_archived"),
                        res.getString("album_name"));
            }
            if (!hasRows) {
                System.out.println("No archived songs found.");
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

            int rows = prep.executeUpdate();
            if (rows > 0) {
                System.out.println("\nSong ID " + id + " archived!");
                viewAllSongs();
            } else {
                System.out.println("\nSong ID " + id + " was not found; no song was archived.");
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

            int rows = prep.executeUpdate();
            if (rows > 0) {
                System.out.println("\nSong ID " + id + " restored!");
                viewAllSongs();
            } else {
                System.out.println("\nSong ID " + id + " was not found; no song was restored.");
            }
        } catch (SQLException e) {
            System.out.println("Restore Song Error: " + e.getMessage());
        }
    }

    static void viewSongById(int id) {
        String query = """
                SELECT songs.id, songs.title, songs.genre, songs.length,
                       songs.is_archived, albums.name AS album_name
                FROM songs
                JOIN albums ON songs.album_id = albums.id
                WHERE songs.id = ?
                """;

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            try (ResultSet res = prep.executeQuery()) {
                if (res.next()) {
                    System.out.printf("%nSong #%d: %s | Genre: %s | Length: %s | Album: %s | Archived: %d%n",
                            res.getInt("id"),
                            res.getString("title"),
                            res.getString("genre"),
                            res.getString("length"),
                            res.getString("album_name"),
                            res.getInt("is_archived"));
                } else {
                    System.out.println("\nSong ID " + id + " not found.");
                }
            }
        } catch (SQLException e) {
            System.out.println("View Song By ID Error: " + e.getMessage());
        }
    }
}