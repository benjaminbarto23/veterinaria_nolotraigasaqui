module com.example.veterinaria_nolotraigasaqui {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires java.sql;

    opens com.example.veterinaria_nolotraigasaqui to javafx.fxml;
    exports com.example.veterinaria_nolotraigasaqui;
}