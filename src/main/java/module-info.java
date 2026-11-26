module com.sistemalogin {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.sistemalogin to javafx.fxml;
    exports com.sistemalogin;
    exports com.sistemalogin.controller;
}