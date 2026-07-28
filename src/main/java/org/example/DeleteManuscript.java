package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteManuscript {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Connect to DB
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/museum?useSSL=false&serverTimezone=UTC",
                    "root",
                    "1234"
            );

            // Ask user for ID
            System.out.print("Enter ID to delete: ");
            int id = sc.nextInt();

            // SQL Query
            String query = "DELETE FROM manuscripts WHERE id=?";

            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, id);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Manuscript Deleted Successfully!");
            } else {
                System.out.println("❌ No record found with that ID");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
