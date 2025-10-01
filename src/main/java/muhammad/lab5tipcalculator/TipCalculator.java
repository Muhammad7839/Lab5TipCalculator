// Package declaration
package muhammad.lab5tipcalculator;

// Import JavaFX classes for application, UI loading, and window management
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

// Main class for the Tip Calculator app, extends JavaFX Application
public class TipCalculator extends Application {
    // Called when the app starts
    @Override
    public void start(Stage stage) throws Exception {
        // Load the UI layout from TipCalculator.fxml
        Parent root = FXMLLoader.load(getClass().getResource("TipCalculator.fxml"));
        // Create a scene using the loaded layout
        Scene scene = new Scene(root);
        // Set the window title
        stage.setTitle("Tip Calculator");
        // Attach the scene to the window
        stage.setScene(scene);
        // Show the window
        stage.show();
    }

    // Main method to launch the JavaFX application
    public static void main(String[] args) {
        launch(args);
    }
}
