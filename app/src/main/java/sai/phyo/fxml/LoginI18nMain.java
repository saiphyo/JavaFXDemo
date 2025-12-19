package sai.phyo.fxml;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Locale;
import java.util.ResourceBundle;

public class LoginI18nMain extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Set desired locale
        Locale locale = new Locale("en", "US");  // English
        // Locale locale = new Locale("fr", "FR"); // French
        // Locale locale = new Locale("de", "DE"); // German

        // Load ResourceBundle for the locale
        ResourceBundle bundle = ResourceBundle.getBundle("Bundle", locale);

        // Create FXMLLoader with ResourceBundle
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(getClass().getResource("LoginI18nForm.fxml"));
        loader.setResources(bundle);  // Set the ResourceBundle

        // Load FXML
        VBox root = loader.load();

        // Create Scene
        Scene scene = new Scene(root, 450, 400);

        // Set window title from bundle
        primaryStage.setTitle(bundle.getString("app.title"));
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

