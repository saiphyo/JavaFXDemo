package sai.phyo.fxml.controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import java.net.URL;
import java.util.ResourceBundle;

public class CardsLayoutController implements Initializable {

    // Inject all card controllers
    @FXML private CardController card1Controller;
    @FXML private CardController card2Controller;
    @FXML private CardController card3Controller;
    @FXML private CardController card4Controller;
    @FXML private CardController card5Controller;
    @FXML private CardController card6Controller;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Populate cards with different content
        card1Controller.setCardContent("Product 1", "High-quality item with excellent features");
        card2Controller.setCardContent("Product 2", "Best seller in our store");
        card3Controller.setCardContent("Product 3", "Limited edition available now");
        card4Controller.setCardContent("Product 4", "Premium quality at affordable price");
        card5Controller.setCardContent("Product 5", "New arrival in collection");
        card6Controller.setCardContent("Product 6", "Customer favorite item");
    }
}