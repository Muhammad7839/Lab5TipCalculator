package muhammad.lab5tipcalculator;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;

// Controller for the Tip Calculator UI
public class TipCalculatorController {
    // Format numbers as currency (e.g., $10.00)
    private static final NumberFormat currency = NumberFormat.getCurrencyInstance();
    // Format numbers as percent (e.g., 15%)
    private static final NumberFormat percent = NumberFormat.getPercentInstance();

    // Default tip percentage is 15%
    private BigDecimal tipPercentage = new BigDecimal(0.15);

    // UI elements from the FXML file
    @FXML private TextField amountTextField;      // Where user enters the bill amount
    @FXML private Label tipPercentageLabel;       // Shows the tip percentage
    @FXML private Slider tipPercentageSlider;     // Lets user choose tip percentage
    @FXML private TextField tipTextField;         // Shows calculated tip
    @FXML private TextField totalTextField;       // Shows total amount (bill + tip)

    // Called when the UI is loaded
    public void initialize() {
        // Set currency rounding (e.g., $10.25 not $10.253)
        currency.setRoundingMode(RoundingMode.HALF_UP);

        // Show the tip percentage on the label as the slider moves
        tipPercentageLabel.textProperty().bind(
                tipPercentageSlider.valueProperty().asString("%.0f%%")
        );

        // Update tip percentage and recalculate when slider moves
        tipPercentageSlider.valueProperty().addListener((o, oldVal, newVal) -> {
            tipPercentage = BigDecimal.valueOf(newVal.doubleValue() / 100.0);
            recompute();
        });

        // Recalculate when the user changes the bill amount
        amountTextField.textProperty().addListener((o, oldVal, newVal) -> recompute());

        // Calculate tip and total once at startup
        recompute();
    }

    // Calculate tip and total, then show them in the UI
    private void recompute() {
        try {
            String raw = amountTextField.getText();
            // If no amount entered, clear tip and total fields
            if (raw == null || raw.trim().isEmpty()) {
                tipTextField.setText("");
                totalTextField.setText("");
                return;
            }

            // Convert entered amount to a number
            BigDecimal amount = new BigDecimal(raw.trim());
            // Calculate tip
            BigDecimal tip = amount.multiply(tipPercentage);
            // Calculate total (bill + tip)
            BigDecimal total = amount.add(tip);

            // Show tip and total in currency format
            tipTextField.setText(currency.format(tip));
            totalTextField.setText(currency.format(total));
        } catch (NumberFormatException ex) {
            // If user enters invalid number, clear tip and total fields
            tipTextField.setText("");
            totalTextField.setText("");
        }
    }
}
