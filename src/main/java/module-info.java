module muhammad.lab5tipcalculator {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens muhammad.lab5tipcalculator to javafx.fxml;
    exports muhammad.lab5tipcalculator;
}