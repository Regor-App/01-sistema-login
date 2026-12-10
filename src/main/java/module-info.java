module com.sistemalogin {
    requires javafx.controls;
    requires java.net.http;
    requires java.sql;
    requires java.desktop;
    requires jdk.httpserver;
    requires jakarta.mail;

    exports com.sistemalogin;
    exports com.sistemalogin.controller;
    exports com.sistemalogin.model;
}
