package com.joysistvi.s20.discussion;

import java.sql.*;

public class Main {
    static String url = "jdbc:mysql://localhost:3306/studio_db";
    static String username = "root";
    static String password = "";

    public static void main(String[] args) {
        //createArtist("Arthur Nery");
        //updateArtist(22, "Arthur Nery (Updated)");
        //deleteArtist(22);
        //archiveArtist(23);
        //restoreArtist(23);
        searchArtist("The");
        viewArtists();
    }

    static Connection connect() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    static void viewArtists() {
        String query = "SELECT * FROM artists WHERE is_Archived = 0 OR is_Archived IS NULL";
        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet res = stmt.executeQuery(query)) {

            System.out.println("\n----Artist----");
            System.out.printf("%-4s %-20s%n", "ID", "Name");

            while (res.next()) {
                int id = res.getInt("id");
                String name = res.getString("name");
                System.out.printf("%-4d %-20s%n", id, name);
            }
        } catch (SQLException e) {
            System.out.println("Read Artist: " + e.getMessage());
        }
    }

    static void createArtist(String name) {
        String query = "INSERT INTO artists (name) VALUES (?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query);
             ) {

            prep.setString(1, name);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist " + name + " added successfully!");
            } else {
                System.out.println("\nNo artist was inserted.");
            }

        } catch (SQLException e) {
            System.out.println("Create Artist Error: " + e.getMessage());
        }


        /*
        - DML (Data Manipulation Language): INSERT, UPDATE, DELETE (adds, modifies, or removes data).
            Typically uses PreparedStatement (specially with '?' parameters to presvent SQL injection)
            and executeUpdate(). which returns the nubmer of affected rows (int)
        - DQL (Data Query Language): SELECT (reads/fetches data from the database).
            Uses executeQuery, which returns a ResultSet.
            Typically uses Statement when there are no parameters.
            NOte: Even for SELECT queries, we still use PreparedStatement whenever there are '?' filters (e.g., WHERE name LIKE ? or WHERE id = ?).
     */
    }

    static void updateArtist(int id, String newName) {
        String query = "UPDATE artists SET name = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, newName);
            prep.setInt(2, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist ID " + id + " updated to " + newName + "!");
            } else {
                System.out.println("\nNo artist was updated.");
            }
        } catch (SQLException e) {
            System.out.println("Update Artist Error: " + e.getMessage());
        }
    }
    //Hard delete / permanent
    static void deleteArtist(int id) {
        String query = "DELETE FROM artists WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist ID " + id + " was deleted successfully!");
            } else {
                System.out.println("\nNo artist was deleted.");
            }
        } catch (SQLException e) {
            System.out.println("Delete Artist Error: " + e.getMessage());
        }
    }
    //soft delete / archive
    static void archiveArtist(int id) {
        String query = "UPDATE artists SET is_Archived = 1 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist ID " + id + " was archived!");
            } else {
                System.out.println("\nNo artist was archived.");
            }
        } catch (SQLException e) {
            System.out.println("Archive Artist Error: " + e.getMessage());
        }
    }

    static void restoreArtist(int id) {
        String query = "UPDATE artists SET is_Archived = 0 WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist ID " + id + " was restored!");
            } else {
                System.out.println("\nNo artist was restored.");
            }
        } catch (SQLException e) {
            System.out.println("Restore Artist Error: " + e.getMessage());
        }
    }

    static void searchArtist(String artistNameKeyword) {
        String query = "SELECT * FROM artists WHERE name LIKE ? AND is_Archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {
            prep.setString(1, "%" + artistNameKeyword + "%");

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n----Artist Search Result----");
                System.out.printf("%-4s %-20s%n", "ID", "Name");

                boolean hasRows = false;
                while (res.next()) {
                    hasRows = true;
                    int id = res.getInt("id");
                    String name = res.getString("name");
                    System.out.printf("%-4d %-20s%n", id, name);
                }
                if (!hasRows) {
                    System.out.println("No matching active artist found");
                }
            }



        } catch (SQLException e) {
            System.out.println("Search Artist Error: " + e.getMessage());
        }
    }
}