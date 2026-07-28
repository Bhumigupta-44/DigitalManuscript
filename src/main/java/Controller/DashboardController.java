package Controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXML;
//import javafx.scene.control.TextField;
//import java.sql.*;
//import javafx.scene.control.Alert;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import javafx.fxml.FXML;
//import javafx.fxml.FXMLLoader;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.Pane;

public class DashboardController {

    @FXML
    private StackPane contentArea;
    // ➕ ADD
    // ➕ ADD
    public void handleAdd() {
        loadUI("/add.fxml");
    }

    // 👁 VIEW
    public void handleView() {
        loadUI("/view.fxml");
    }

    // ✏ UPDATE
    public void handleUpdate() {
        loadUI("/update.fxml");
    }

    // ❌ DELETE
    public void handleDelete() {
        loadUI("/delete.fxml");
    }
    private void loadUI(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Pane pane = loader.load();

            contentArea.getChildren().clear(); // remove old screen
            contentArea.getChildren().add(pane); // load new screen

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // 🔁 COMMON METHOD
    private void openScreen(String fxml, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));

            if (loader.getLocation() == null) {
                System.out.println("FXML NOT FOUND: " + fxml);
                return;
            }

            Scene scene = new Scene(loader.load(), 900, 600);

            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}