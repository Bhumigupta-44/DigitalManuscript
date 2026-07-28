package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateManuscript {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Connect to DB
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/museum?useSSL=false&serverTimezone=UTC",
                    "root",
                    "1234"
            );

            // Ask which record to update
            System.out.print("Enter ID to update: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline

            // New values
            System.out.print("Enter New Title: ");
            String title = sc.nextLine();

            System.out.print("Enter New Author: ");
            String author = sc.nextLine();

            System.out.print("Enter New Category: ");
            String category = sc.nextLine();

            System.out.print("Enter New Year: ");
            int year = sc.nextInt();

            // SQL Query
            String query = "UPDATE manuscripts SET title=?, author=?, category=?, year=? WHERE id=?";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, title);
            pst.setString(2, author);
            pst.setString(3, category);
            pst.setInt(4, year);
            pst.setInt(5, id);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Manuscript Updated Successfully!");
            } else {
                System.out.println("❌ No record found with that ID");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}