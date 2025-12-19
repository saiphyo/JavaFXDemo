package sai.phyo.fxml;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;


public class HelloWorldMain extends Application {
	public static void main(String[] args) {
		Application.launch(args);
	}

	@Override
	public void start(Stage stage) throws IOException {
		URL fxmlUrl = getClass().getResource("HelloWorld.fxml");
        //System.out.println("FXML URL: " + fxmlUrl);
        if (fxmlUrl == null) {
            System.err.println("FXML file not found on classpath");
            Platform.exit();
            return;
        }
		VBox root = FXMLLoader.<VBox>load(fxmlUrl);
		Scene scene = new Scene(root);
		stage.setScene(scene);
		stage.setTitle("Hello FXML");
		stage.show();
	}



}
