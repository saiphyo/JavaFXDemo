package sai.phyo.fxml;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Main launcher to test the different FXML + static-workaround examples.
 * Make sure your FXML files are in src/main/resources/sai/phyo/fxml.
 */
public class FXMLStaticMain extends Application {

	private static final String START_FXML = "/sai/phyo/fxml/LoginViewConstant.fxml";
    // private static final String START_FXML = "/sai/phyo/fxml/RegistrationView.fxml";
    // private static final String START_FXML = "/sai/phyo/fxml/LoginView.fxml";
    // private static final String START_FXML = "/sai/phyo/fxml/ProfileView.fxml";
    // private static final String START_FXML = "/sai/phyo/fxml/FormView.fxml";
    // private static final String START_FXML = "/sai/phyo/fxml/LayoutView.fxml";
    // private static final String START_FXML = "/sai/phyo/fxml/DataView.fxml";


    @Override
    public void start(Stage primaryStage) throws Exception {
        // Load chosen FXML
        FXMLLoader loader = new FXMLLoader(getClass().getResource(START_FXML));
        Parent root = loader.load();

        // Optional: get controller if you want to call methods manually
        Object controller = loader.getController();
        System.out.println("Loaded controller: " + controller);

        // Create scene
        Scene scene = new Scene(root);

        // Basic stage setup
        primaryStage.setTitle("FXML Static Import Workarounds Demo");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}