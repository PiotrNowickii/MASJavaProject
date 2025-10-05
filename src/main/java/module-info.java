module com.example.mas_19c_nowicki_piotr_s24667 {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;

    opens com.example.mas_19c_nowicki_piotr_s24667 to javafx.fxml;
    exports model;
    exports com.example.mas_19c_nowicki_piotr_s24667;
    exports controllers;
    opens controllers to javafx.fxml;
}