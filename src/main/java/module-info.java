module com.codegym.demogui {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.codegym.demogui to javafx.fxml;
    exports com.codegym.demogui;
}