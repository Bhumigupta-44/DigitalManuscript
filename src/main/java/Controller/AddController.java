package Controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddController {

    @FXML private TextField titleField;
    @FXML private TextField authorField;
    @FXML private TextField yearField;

    // ✅ KEEP DROPDOWNS
    @FXML private ComboBox<String> categoryBox;
    @FXML private ComboBox<String> conceptBox;

    @FXML private TextField locationField;
    @FXML private TextArea descriptionField; // ✅ FIXED TYPE

    // ✅ KEEP YOUR DROPDOWN OPTIONS
    @FXML
    public void initialize() {

        categoryBox.getItems().addAll(
                "Religion",
                "History",
                "Art",
                "Science"
        );

        conceptBox.getItems().addAll(
                "Krishna",
                "Mahabharata",
                "Vedas",
                "Culture"
        );
    }

    @FXML
    public void handleSave() {
        System.out.println("CLICK WORKING");
        ((javafx.stage.Stage) titleField.getScene().getWindow()).close();

        try {
            Connection con = DbConnection.getConnection();

            String query = "INSERT INTO manuscripts (title, author, year, category, concept, location, description) VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, titleField.getText());
            ps.setString(2, authorField.getText());
            ps.setString(3, yearField.getText());

            // ✅ USE DROPDOWN VALUES (NOT REMOVED)
            ps.setString(4, categoryBox.getValue());
            ps.setString(5, conceptBox.getValue());

            ps.setString(6, locationField.getText());
            ps.setString(7, descriptionField.getText());

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Manuscript Added Successfully");

                // optional clear
                titleField.clear();
                authorField.clear();
                yearField.clear();
                categoryBox.setValue(null);
                conceptBox.setValue(null);
                locationField.clear();
                descriptionField.clear();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText("Manuscript Added Successfully!");
        alert.showAndWait();
    }
}