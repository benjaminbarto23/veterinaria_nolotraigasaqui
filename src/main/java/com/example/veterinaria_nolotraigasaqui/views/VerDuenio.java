
package com.example.veterinaria_nolotraigasaqui.views;

import com.example.veterinaria_nolotraigasaqui.HelloApplication;
import com.example.veterinaria_nolotraigasaqui.controller.DatabaseConnection;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VerDuenio {

    public void pantallaDuenios(Stage stage) {

        Label titulo = new Label("Dueños registrados");

        TableView<DuenioTabla> tabla = new TableView<>();

        TableColumn<DuenioTabla, String> colRut =
                new TableColumn<>("RUT");

        colRut.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getRut()
                ));

        TableColumn<DuenioTabla, String> colNombre =
                new TableColumn<>("Nombre completo");

        colNombre.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getNombre()
                ));

        TableColumn<DuenioTabla, String> colTelefono =
                new TableColumn<>("Teléfono");

        colTelefono.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getTelefono()
                ));

        TableColumn<DuenioTabla, String> colMascotas =
                new TableColumn<>("Mascotas asociadas");

        colMascotas.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().getMascotas()
                ));

        tabla.getColumns().addAll(
                colRut, colNombre, colTelefono, colMascotas
        );

        colRut.setPrefWidth(110);
        colNombre.setPrefWidth(180);
        colTelefono.setPrefWidth(110);
        colMascotas.setPrefWidth(220);

        ObservableList<DuenioTabla> lista =
                FXCollections.observableArrayList();

        Label lblMensaje = new Label();

        String sql = "SELECT d.rut, d.nombre_completo, d.telefono, " +
                "GROUP_CONCAT(m.nombre SEPARATOR ', ') AS mascotas " +
                "FROM duenos d " +
                "LEFT JOIN mascotas m ON d.rut = m.rut_dueno " +
                "GROUP BY d.rut, d.nombre_completo, d.telefono " +
                "ORDER BY d.nombre_completo";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                String mascotas = rs.getString("mascotas");

                if (mascotas == null || mascotas.isEmpty()) {
                    mascotas = "Sin mascotas registradas";
                }

                lista.add(new DuenioTabla(
                        rs.getString("rut"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono"),
                        mascotas
                ));
            }

            tabla.setItems(lista);

            if (lista.isEmpty()) {
                lblMensaje.setText("No hay dueños registrados.");
            }

        } catch (SQLException e) {
            lblMensaje.setText("Error al cargar dueños: " + e.getMessage());
            e.printStackTrace();
        }

        Button btnVolver = new Button("Volver");

        btnVolver.setOnAction(event ->
                HelloApplication.mostrarMenu(stage)
        );

        VBox contenedor = new VBox(
                15,
                titulo,
                tabla,
                lblMensaje,
                btnVolver
        );

        contenedor.setPadding(new Insets(20));

        Scene scene = new Scene(contenedor, 750, 500);

        stage.setTitle("Ver dueños");
        stage.setScene(scene);
        stage.show();
    }

    public static class DuenioTabla {

        private final String rut;
        private final String nombre;
        private final String telefono;
        private final String mascotas;

        public DuenioTabla(
                String rut,
                String nombre,
                String telefono,
                String mascotas) {

            this.rut = rut;
            this.nombre = nombre;
            this.telefono = telefono;
            this.mascotas = mascotas;
        }

        public String getRut() {
            return rut;
        }

        public String getNombre() {
            return nombre;
        }

        public String getTelefono() {
            return telefono;
        }

        public String getMascotas() {
            return mascotas;
        }
    }
}
