package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/role.fxml"));
        Scene scene = new Scene(loader.load());

        stage.setTitle("Digital Heritage Archive");
        stage.setScene(scene);

        stage.setMaximized(true); // FULL SCREEN 🔥

        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}