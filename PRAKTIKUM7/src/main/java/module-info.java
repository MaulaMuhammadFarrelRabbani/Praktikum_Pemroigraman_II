module com.example.praktikum7 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.praktikum7.application to javafx.fxml;
    opens com.example.praktikum7.controller to javafx.fxml;
    opens com.example.praktikum7.model to javafx.base;

    exports com.example.praktikum7.application;
}