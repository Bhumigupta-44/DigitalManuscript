package Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.stage.Stage;

public class RoleController {

    // 🔐 ADMIN BUTTON
    public void handleAdmin(ActionEvent event) {
        try {
            System.out.println("Admin clicked"); // debug

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/login.fxml"));
            Scene scene = new Scene(loader.load(), 400, 300);

            Stage stage = new Stage();
            stage.setTitle("Admin Login");
            stage.setScene(scene);
            stage.show();

            // close current window
            ((Stage)((Node)event.getSource()).getScene().getWindow()).close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 👁 VISITOR BUTTON
    public void handleVisitor(ActionEvent event) {
        try {
            System.out.println("Visitor clicked"); // debug

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view.fxml"));
            Scene scene = new Scene(loader.load(), 900, 600);

            Stage stage = new Stage();
            stage.setTitle("View Manuscripts");
            stage.setScene(scene);
            stage.show();

            // close current window
            ((Stage)((Node)event.getSource()).getScene().getWindow()).close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}