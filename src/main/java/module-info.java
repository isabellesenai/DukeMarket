module br.dev.bella.dukemarket.javafx {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    
    requires java.sql;
    
    opens br.dev.bella.dukemarket.javafx to javafx.fxml;
    opens br.dev.bella.dukemarket.javafx.controller to javafx.fxml;
    
    exports br.dev.bella.dukemarket.javafx;
    exports br.dev.bella.dukemarket.javafx.controller;
    exports br.dev.bella.dukemarket.javafx.DAO;
    exports br.dev.bella.dukemarket.javafx.model;
    exports connection;
    
    requires mysql.connector.java;
}