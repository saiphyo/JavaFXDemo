package sai.phyo.fxml.controllers;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import java.net.URL;
import java.util.ResourceBundle;

/**
 * Controller for PropertyExample.fxml
 * Demonstrates both attribute-based and property-element-based property setting
 */
public class PropertyExampleController implements Initializable {

    // Attribute-based properties
    @FXML private Label attributeTitleLabel;
    @FXML private TextArea attributeExplanation;

    // Property element-based properties
    @FXML private Label propertyElementTitleLabel;
    @FXML private TextArea propertyElementExplanation;

    // GridPane example with constraints
    @FXML private GridPane formGrid;
    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private TextField phoneField;

    // Status area
    @FXML private Label statusLabel;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        System.out.println("Initializing PropertyExampleController...");

        // Configure explanations
        setupAttributeExplanation();
        setupPropertyElementExplanation();

        // Log the GridPane constraints set via FXML
        logGridPaneConstraints();

        // Set initial status
        statusLabel.setText("Application ready! Try entering data in the form.");
        statusLabel.setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold;");

        System.out.println("Controller initialization complete!");
    }

    private void setupAttributeExplanation() {
        String explanation = """
            ATTRIBUTE-BASED PROPERTIES
            ===========================

            In FXML, you can set properties as XML attributes on elements.

            Example:
            <Label text="Hello"
                   style="-fx-font-size: 18;"
                   prefWidth="300"
                   prefHeight="50"
                   visible="true" />

            FXMLLoader converts these to method calls:
            - text="Hello" → label.setText("Hello")
            - prefWidth="300" → label.setPrefWidth(300)
            - visible="true" → label.setVisible(true)
            - style="..." → label.setStyle("...")

            Simple values (Strings, numbers, booleans) work best.
            Type conversion happens automatically.
            """;
        attributeExplanation.setText(explanation);
        attributeExplanation.setWrapText(true);
        //attributeExplanation.setEditable(false);
    }

    private void setupPropertyElementExplanation() {
        String explanation = """
            PROPERTY ELEMENT-BASED PROPERTIES
            ==================================

            For complex/object-valued properties, use child XML elements.
            Format: <ClassName.propertyName>

            Example 1 - Padding (Insets object):
            <VBox>
                <VBox.padding>
                    <Insets top="10" right="20" bottom="10" left="20" />
                </VBox.padding>
            </VBox>

            Equivalent: vbox.setPadding(new Insets(10, 20, 10, 20))

            Example 2 - GridPane Constraints:
            <Label text="Name:">
                <GridPane.rowIndex>0</GridPane.rowIndex>
                <GridPane.columnIndex>0</GridPane.columnIndex>
            </Label>

            Equivalent: GridPane.setRowIndex(label, 0)
                       GridPane.setColumnIndex(label, 0)

            Example 3 - Children Collection:
            <VBox>
                <VBox.children>
                    <Label text="Item 1" />
                    <Label text="Item 2" />
                </VBox.children>
            </VBox>

            Property elements handle nested objects and collections.
            """;
        propertyElementExplanation.setText(explanation);
        //propertyElementExplanation.setWrapText(true);
        //propertyElementExplanation.setEditable(false);
    }

    private void logGridPaneConstraints() {
        System.out.println("\n=== GridPane Constraints Set via Property Elements ===");

        if (nameField != null) {
            Integer row = GridPane.getRowIndex(nameField);
            Integer col = GridPane.getColumnIndex(nameField);
            System.out.println("nameField: row=" + row + ", col=" + col);
        }

        if (emailField != null) {
            Integer row = GridPane.getRowIndex(emailField);
            Integer col = GridPane.getColumnIndex(emailField);
            System.out.println("emailField: row=" + row + ", col=" + col);
        }

        if (phoneField != null) {
            Integer row = GridPane.getRowIndex(phoneField);
            Integer col = GridPane.getColumnIndex(phoneField);
            System.out.println("phoneField: row=" + row + ", col=" + col);
        }

        System.out.println("========================================================\n");
    }

    @FXML
    public void handleSubmitForm() {
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();

        if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            statusLabel.setText("❌ All fields are required!");
            statusLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold;");
            return;
        }

        statusLabel.setText("✓ Form submitted! Name: " + name + ", Email: " + email + ", Phone: " + phone);
        statusLabel.setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold;");

        System.out.println("Form submitted with: Name=" + name + ", Email=" + email + ", Phone=" + phone);
    }

    @FXML
    public void handleClearForm() {
        nameField.clear();
        emailField.clear();
        phoneField.clear();
        statusLabel.setText("Form cleared!");
        statusLabel.setStyle("-fx-text-fill: #3498db; -fx-font-weight: bold;");

        System.out.println("Form cleared");
    }
}

