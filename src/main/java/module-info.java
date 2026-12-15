
module com.example.veterinaria_nolotraigasaqui {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires java.sql;

    opens com.example.veterinaria_nolotraigasaqui to javafx.fxml;
    opens com.example.veterinaria_nolotraigasaqui.controller to javafx.fxml;


    opens com.example.veterinaria_nolotraigasaqui.views to javafx.base;

    exports com.example.veterinaria_nolotraigasaqui;
    exports com.example.veterinaria_nolotraigasaqui.controller;
    exports com.example.veterinaria_nolotraigasaqui.views;
    exports com.example.veterinaria_nolotraigasaqui.model;
}
