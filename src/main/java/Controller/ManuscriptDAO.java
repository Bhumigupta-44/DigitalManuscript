package Controller;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class ManuscriptDAO {

    public static void insertData(String title, String author, String year,
                                  String category, String concept,
                                  String location, String description) {

        try {
            // 🔗 Get connection (you already have this class)
            Connection con = DbConnection.getConnection();

            // 📝 SQL query
            String query = "INSERT INTO manuscripts (title, author, year, category, concept, location, description) VALUES (?, ?, ?, ?, ?, ?, ?)";

            // 🔧 Prepare statement
            PreparedStatement ps = con.prepareStatement(query);

            // 🎯 Set values
            ps.setString(1, title);
            ps.setString(2, author);
            ps.setString(3, year);
            ps.setString(4, category);
            ps.setString(5, concept);
            ps.setString(6, location);
            ps.setString(7, description);

            // 🚀 Execute
            ps.executeUpdate();

            System.out.println("Data saved successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}