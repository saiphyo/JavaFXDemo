package sai.phyo.fxml.models;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.binding.Bindings;

/**
 * Model class for cart items
 * Uses Observable Properties for FXML Property Binding
 */
public class ShoppingCartItem {
    private StringProperty name;
    private DoubleProperty price;
    private IntegerProperty quantity;
    private DoubleProperty totalPrice; // Calculated binding

    public ShoppingCartItem(String name, double price, int quantity) {
        this.name = new SimpleStringProperty(name);
        this.price = new SimpleDoubleProperty(price);
        this.quantity = new SimpleIntegerProperty(quantity);

        // CONCEPT 4: Property Binding
        // totalPrice is automatically calculated whenever price or quantity changes
        this.totalPrice = new SimpleDoubleProperty();
        this.totalPrice.bind(
            Bindings.createDoubleBinding(
                () -> this.price.get() * this.quantity.get(),
                this.price,
                this.quantity
            )
        );
    }

    // Getters and Properties
    public String getName() {
        return name.get();
    }

    public StringProperty nameProperty() {
        return name;
    }

    public double getPrice() {
        return price.get();
    }

    public DoubleProperty priceProperty() {
        return price;
    }

    public int getQuantity() {
        return quantity.get();
    }

    public IntegerProperty quantityProperty() {
        return quantity;
    }

    public double getTotalPrice() {
        return totalPrice.get();
    }

    public DoubleProperty totalPriceProperty() {
        return totalPrice;
    }
}