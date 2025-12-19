package sai.phyo.fxml;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class DashboardMain extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/sai/phyo/fxml/views/dashboard.fxml")
        );
        HBox root = loader.load();

        Scene scene = new Scene(root, 800, 500);
        primaryStage.setTitle("Dashboard with Nested Controllers");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}