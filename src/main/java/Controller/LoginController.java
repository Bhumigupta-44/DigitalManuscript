package Controller;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;

    // 🔐 ADMIN LOGIN
    public void handleAdminLogin() {
        String user = usernameField.getText();
        String pass = passwordField.getText();

        if (user.equals("admin") && pass.equals("123")) {
            openScreen("/dashboard.fxml", "Admin Dashboard");
        } else {
            System.out.println("Invalid credentials");
        }

    }

    // 👤 USER ACCESS
    public void handleUserAccess() {
        openScreen("/view.fxml", "Explore Manuscripts");
    }

    private void openScreen(String fxml, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Scene scene = new Scene(loader.load(), 1000, 600);

            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(scene);
            stage.show();
            stage.setMaximized(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void handleVisitor() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view.fxml"));
            Scene scene = new Scene(loader.load(), 900, 600);

            Stage stage = new Stage();
            stage.setTitle("View Manuscripts");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}