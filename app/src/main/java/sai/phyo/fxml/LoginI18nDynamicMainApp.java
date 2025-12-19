package sai.phyo.fxml;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.Locale;
import java.util.ResourceBundle;

public class LoginI18nDynamicMainApp extends Application {

    private Stage primaryStage;
    private BorderPane rootLayout;

    // Available locales
    private static final Locale[] LOCALES = {
        new Locale("en", "US"),
        new Locale("fr", "FR"),
        new Locale("de", "DE")
    };

    @Override
    public void start(Stage primaryStage) {
        this.primaryStage = primaryStage;

        // Create root layout
        rootLayout = new BorderPane();

        // Add language selector at top
        HBox languageBar = createLanguageSelector();
        rootLayout.setTop(languageBar);

        // Load initial content with default locale
        loadContent(LOCALES[0]);

        Scene scene = new Scene(rootLayout, 500, 450);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Creates a language selector toolbar
     */
    private HBox createLanguageSelector() {
        HBox hbox = new HBox(10);
        hbox.setStyle("-fx-padding: 10; -fx-background-color: #34495e; -fx-alignment: center;");

        ComboBox<String> languageCombo = new ComboBox<>();
        languageCombo.getItems().addAll("English", "Français", "Deutsch");
        languageCombo.setValue("English");
        languageCombo.setStyle("-fx-font-size: 12;");

        Button changeBtn = new Button("Change Language");
        changeBtn.setStyle("-fx-font-size: 12; -fx-background-color: #3498db; -fx-text-fill: white;");

        changeBtn.setOnAction(e -> {
            int index = languageCombo.getSelectionModel().getSelectedIndex();
            loadContent(LOCALES[index]);
        });

        hbox.getChildren().addAll(languageCombo, changeBtn);
        return hbox;
    }

    /**
     * Loads FXML content with specified locale
     */
    private void loadContent(Locale locale) {
        try {
            // Load ResourceBundle for locale
            ResourceBundle bundle = ResourceBundle.getBundle("Bundle", locale);

            // Create FXMLLoader with bundle
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("LoginI18nForm.fxml"));
            loader.setResources(bundle);

            // Load FXML
            VBox content = loader.load();

            // Update layout
            rootLayout.setCenter(content);

            // Update window title
            primaryStage.setTitle(bundle.getString("app.title"));

            System.out.println("Switched to locale: " + locale.getDisplayName());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}


