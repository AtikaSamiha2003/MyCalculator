module com.mycompany.mycalculator {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.mycalculator to javafx.fxml;
    exports com.mycompany.mycalculator;
}
