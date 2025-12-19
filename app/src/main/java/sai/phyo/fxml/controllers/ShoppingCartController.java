package sai.phyo.fxml.controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import sai.phyo.fxml.models.ShoppingCartItem;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * Controller demonstrating:
 * 1. Using Constants (fx:constant)
 * 2. Referencing Elements (fx:reference)
 * 3. Copying Elements (fx:copy)
 * 4. Property Binding
 */
public class ShoppingCartController implements Initializable {

    // ===================== FXML Injections =====================
    @FXML
    private TextField productName;

    @FXML
    private TextField priceInput;

    @FXML
    private Spinner<Integer> quantitySpinner;

    @FXML
    private VBox cartItemsContainer;

    @FXML
    private Label subtotalLabel;

    @FXML
    private Label taxLabel;

    @FXML
    private Label totalLabel;

    @FXML
    private Label statusLabel;

    @FXML
    private Label cartItemTemplate;

    // ===================== Constants (referenced in FXML) =====================
    private static final double TAX_RATE = 0.1; // 10% tax
    private static final double DEFAULT_PRICE = 29.99;

    // ===================== Data Models =====================
    private ObservableList<ShoppingCartItem> cartItems;
    private double subtotal = 0.0;

    /**
     * CONCEPT 4: Property Binding Setup
     * Initialize is called after FXML loads
     * Here we bind properties and set up listeners
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("ShoppingCartController initialized!");

        // Initialize cart items list
        cartItems = FXCollections.observableArrayList();

        // BINDING EXAMPLE 1: Bind status label to cart size
        // Whenever cartItems changes, update the status label
        cartItems.addListener((ListChangeListener<? super ShoppingCartItem>) (obs) -> {
            updateStatusLabel();
        });

        // Initialize quantity spinner (start at 1)
        // Ensure the spinner has a value factory; if FXML didn't create one, create it here
        if (quantitySpinner.getValueFactory() == null) {
            quantitySpinner.setValueFactory(new javafx.scene.control.SpinnerValueFactory.IntegerSpinnerValueFactory(1, 100, 1));
        } else {
            quantitySpinner.getValueFactory().setValue(1);
        }

        // BINDING EXAMPLE 2: Text field listeners for live updates
        priceInput.textProperty().addListener((obs, oldVal, newVal) -> {
            updateTotals();
        });

        System.out.println("Bindings established!");
    }

    /**
     * Event handler: Add item to cart
     * Demonstrates use of injected FXML fields
     */
    @FXML
    public void handleAddToCart() {
        String name = productName.getText();
        String priceStr = priceInput.getText();
        Integer quantity = quantitySpinner.getValue();

        // Validation
        if (name.isEmpty()) {
            showAlert("Please enter product name!");
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceStr);
            if (price <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            showAlert("Invalid price! Use format: 29.99");
            return;
        }

        // Create cart item
        ShoppingCartItem item = new ShoppingCartItem(name, price, quantity);
        cartItems.add(item);

        // Add to UI
        addItemToCartDisplay(item);

        // Update totals
        updateTotals();

        // Clear inputs for next item
        productName.clear();
        priceInput.setText(String.valueOf(DEFAULT_PRICE));
        quantitySpinner.getValueFactory().setValue(1);
    }

    /**
     * Add visual representation of cart item to container
     *
     * CONCEPT 3: Copying Elements (fx:copy)
     * In a real app, you'd clone the cartItemTemplate label
     * Here we create a new label with similar styling
     */
    private void addItemToCartDisplay(ShoppingCartItem item) {
        // Create label (copying template styling from FXML)
        Label itemLabel = new Label();

        // Copy styling and properties from template
        itemLabel.setStyle("-fx-font-size: 12; -fx-padding: 5;");

        // CONCEPT 4: Property Binding
        // Bind label text to item's calculated price
        // Use StringBinding for formatted display
        itemLabel.textProperty().bind(
            item.nameProperty().concat(" x")
                .concat(item.quantityProperty().asString())
                .concat(" = $")
                .concat(item.totalPriceProperty().asString("%.2f"))
        );

        cartItemsContainer.getChildren().add(itemLabel);
    }

    /**
     * Update totals using references to cart items
     *
     * CONCEPT 2: Referencing Elements (fx:reference)
     * In FXML, we reference calculation results across labels
     * Here we calculate based on cart items
     */
    private void updateTotals() {
        // Calculate subtotal
        subtotal = cartItems.stream()
            .mapToDouble(item -> item.getPrice() * item.getQuantity())
            .sum();

        // CONCEPT 1: Using Constants (fx:constant)
        // Use TAX_RATE constant defined in FXML
        double tax = subtotal * TAX_RATE; // TAX_RATE = 0.1 (10%)
        double total = subtotal + tax;

        // Update labels (these are referenced in FXML)
        subtotalLabel.setText(String.format("$%.2f", subtotal));
        taxLabel.setText(String.format("$%.2f", tax));
        totalLabel.setText(String.format("$%.2f", total));
    }

    /**
     * CONCEPT 4: Property Binding
     * Update status label with binding to item count
     */
    private void updateStatusLabel() {
        int itemCount = cartItems.size();
        int totalQty = cartItems.stream()
            .mapToInt(ShoppingCartItem::getQuantity)
            .sum();

        statusLabel.setText(itemCount + " product(s), " + totalQty + " total items in cart");
    }

    /**
     * Clear cart
     */
    @FXML
    public void handleClearCart() {
        cartItems.clear();
        cartItemsContainer.getChildren().clear();
        subtotal = 0.0;
        updateTotals();
        updateStatusLabel();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Input Error");
        alert.setContentText(message);
        alert.showAndWait();
    }
}