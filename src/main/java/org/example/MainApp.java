package org.example;

import java.sql.*;
import java.util.Scanner;

public class MainApp {

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            // Connect to database
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/museum?useSSL=false&serverTimezone=UTC",
                    "root",
                    "1234"
            );

            while (true) {
                System.out.println("\n===== Digital Manuscript System =====");
                System.out.println("1. Add Manuscript");
                System.out.println("2. View Manuscripts");
                System.out.println("3. Update Manuscript");
                System.out.println("4. Delete Manuscript");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine(); // clear buffer

                switch (choice) {
                    case 1:
                        addManuscript();
                        break;
                    case 2:
                        viewManuscripts();
                        break;
                    case 3:
                        updateManuscript();
                        break;
                    case 4:
                        deleteManuscript();
                        break;
                    case 5:
                        System.out.println("Exiting...");
                        con.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice!");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ADD
    public static void addManuscript() {
        try {
            System.out.print("Enter Title: ");
            String title = sc.nextLine();

            System.out.print("Enter Author: ");
            String author = sc.nextLine();

            System.out.print("Enter Category: ");
            String category = sc.nextLine();

            System.out.print("Enter Year: ");
            int year = sc.nextInt();
            sc.nextLine();

            String query = "INSERT INTO manuscripts (title, author, category, year) VALUES (?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, title);
            pst.setString(2, author);
            pst.setString(3, category);
            pst.setInt(4, year);

            pst.executeUpdate();

            System.out.println("✅ Manuscript Added!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // VIEW
    public static void viewManuscripts() {
        try {
            String query = "SELECT * FROM manuscripts";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            System.out.println("\n📚 Manuscripts:");

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Title: " + rs.getString("title"));
                System.out.println("Author: " + rs.getString("author"));
                System.out.println("Category: " + rs.getString("category"));
                System.out.println("Year: " + rs.getInt("year"));
                System.out.println("----------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public static void updateManuscript() {
        try {
            System.out.print("Enter ID to update: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Title: ");
            String title = sc.nextLine();

            System.out.print("Enter New Author: ");
            String author = sc.nextLine();

            System.out.print("Enter New Category: ");
            String category = sc.nextLine();

            System.out.print("Enter New Year: ");
            int year = sc.nextInt();
            sc.nextLine();

            String query = "UPDATE manuscripts SET title=?, author=?, category=?, year=? WHERE id=?";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, title);
            pst.setString(2, author);
            pst.setString(3, category);
            pst.setInt(4, year);
            pst.setInt(5, id);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Updated Successfully!");
            } else {
                System.out.println("❌ Record not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public static void deleteManuscript() {
        try {
            System.out.print("Enter ID to delete: ");
            int id = sc.nextInt();
            sc.nextLine();

            String query = "DELETE FROM manuscripts WHERE id=?";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Deleted Successfully!");
            } else {
                System.out.println("❌ Record not found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
