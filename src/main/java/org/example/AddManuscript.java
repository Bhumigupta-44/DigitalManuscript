package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class AddManuscript {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // DB connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/museum?useSSL=false&serverTimezone=UTC",
                    "root",
                    "1234"   // your password
            );

            // Take input from user
            System.out.print("Enter Title: ");
            String title = sc.nextLine();

            System.out.print("Enter Author: ");
            String author = sc.nextLine();

            System.out.print("Enter Category: ");
            String category = sc.nextLine();

            System.out.print("Enter Year: ");
            int year = sc.nextInt();

            // SQL Query
            String query = "INSERT INTO manuscripts (title, author, category, year) VALUES (?, ?, ?, ?)";

            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, title);
            pst.setString(2, author);
            pst.setString(3, category);
            pst.setInt(4, year);

            // Execute
            pst.executeUpdate();

            System.out.println("✅ Manuscript Added Successfully!");

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}