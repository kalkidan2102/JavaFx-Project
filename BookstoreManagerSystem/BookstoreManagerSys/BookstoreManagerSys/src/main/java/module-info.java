module libroflow {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.base;

    opens com.libroflow.controller to javafx.fxml;
    opens com.libroflow.model to javafx.base;

    exports com.libroflow;
    exports com.libroflow.model;
    exports com.libroflow.service;
    exports com.libroflow.controller;
}
