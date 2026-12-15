
package com.example.veterinaria_nolotraigasaqui.views;

import com.example.veterinaria_nolotraigasaqui.HelloApplication;
import com.example.veterinaria_nolotraigasaqui.controller.DatabaseConnection;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CrearConsulta {

    public void pantallaConsulta(Stage stage) {

        Label titulo = new Label("Registrar Consulta");

        ComboBox<String> cbMascota = new ComboBox<>();
        cbMascota.setPromptText("Seleccionar mascota");

        DatePicker dpFecha = new DatePicker();

        TextField txtMotivo = new TextField();
        TextField txtDiagnostico = new TextField();
        TextField txtTratamiento = new TextField();
        TextField txtVeterinario = new TextField();
        TextField txtPrecio = new TextField();

        TextField txtDescuento = new TextField("0");

        Label lblTotalDescuento = new Label("$0");
        Label lblPrecioFinal = new Label("$0");

        GridPane formulario = new GridPane();
        formulario.setHgap(10);
        formulario.setVgap(12);

        formulario.add(new Label("Mascota:"), 0, 0);
        formulario.add(cbMascota, 1, 0);

        formulario.add(new Label("Fecha:"), 0, 1);
        formulario.add(dpFecha, 1, 1);

        formulario.add(new Label("Motivo:"), 0, 2);
        formulario.add(txtMotivo, 1, 2);

        formulario.add(new Label("Diagnóstico:"), 0, 3);
        formulario.add(txtDiagnostico, 1, 3);

        formulario.add(new Label("Tratamiento:"), 0, 4);
        formulario.add(txtTratamiento, 1, 4);

        formulario.add(new Label("Veterinario:"), 0, 5);
        formulario.add(txtVeterinario, 1, 5);

        formulario.add(new Label("Precio:"), 0, 6);
        formulario.add(txtPrecio, 1, 6);

        formulario.add(new Label("Descuento (%):"), 0, 7);
        formulario.add(txtDescuento, 1, 7);

        formulario.add(new Label("Total descontado:"), 0, 8);
        formulario.add(lblTotalDescuento, 1, 8);

        formulario.add(new Label("Precio final:"), 0, 9);
        formulario.add(lblPrecioFinal, 1, 9);

        Label lblMensaje = new Label();

        // Calcular descuento y precio final automáticamente
        Runnable calcularPrecioFinal = () -> {
            try {
                int precio = Integer.parseInt(txtPrecio.getText().trim());
                int descuento = Integer.parseInt(txtDescuento.getText().trim());

                if (precio < 0 || descuento < 0 || descuento > 100) {
                    lblTotalDescuento.setText("$0");
                    lblPrecioFinal.setText("Revisa los valores");
                    return;
                }

                int totalDescuento = precio * descuento / 100;
                int precioFinal = precio - totalDescuento;

                lblTotalDescuento.setText("$" + totalDescuento);
                lblPrecioFinal.setText("$" + precioFinal);

            } catch (NumberFormatException e) {
                lblTotalDescuento.setText("$0");
                lblPrecioFinal.setText("$0");
            }
        };

        txtPrecio.textProperty().addListener(
                (observable, anterior, nuevo) -> calcularPrecioFinal.run()
        );

        txtDescuento.textProperty().addListener(
                (observable, anterior, nuevo) -> calcularPrecioFinal.run()
        );

        Button btnGuardar = new Button("Guardar consulta");
        Button btnVolver = new Button("Volver");

        // Cargar mascotas registradas
        try (Connection con = DatabaseConnection.getConnection()) {

            String sql = "SELECT id, nombre FROM mascotas";

            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                cbMascota.getItems().add(
                        rs.getInt("id") + " - " + rs.getString("nombre")
                );
            }

        } catch (SQLException e) {
            lblMensaje.setText("Error al cargar mascotas.");
            e.printStackTrace();
        }

        // Guardar consulta
        btnGuardar.setOnAction(event -> {

            if (cbMascota.getValue() == null ||
                    dpFecha.getValue() == null ||
                    txtMotivo.getText().trim().isEmpty() ||
                    txtVeterinario.getText().trim().isEmpty() ||
                    txtPrecio.getText().trim().isEmpty() ||
                    txtDescuento.getText().trim().isEmpty()) {

                lblMensaje.setText("Completa los campos obligatorios.");
                return;
            }

            try {

                int idMascota = Integer.parseInt(
                        cbMascota.getValue().split(" - ")[0]
                );

                int precio = Integer.parseInt(txtPrecio.getText().trim());
                int descuento = Integer.parseInt(txtDescuento.getText().trim());

                if (precio < 0) {
                    lblMensaje.setText("El precio no puede ser negativo.");
                    return;
                }

                if (descuento < 0 || descuento > 100) {
                    lblMensaje.setText("El descuento debe estar entre 0 y 100.");
                    return;
                }

                String sql = "INSERT INTO consultas " +
                        "(id_mascota, fecha, motivo, diagnostico, " +
                        "tratamiento, veterinario, precio, descuento) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

                try (Connection con = DatabaseConnection.getConnection();
                     PreparedStatement pst = con.prepareStatement(sql)) {

                    pst.setInt(1, idMascota);
                    pst.setDate(2, java.sql.Date.valueOf(dpFecha.getValue()));
                    pst.setString(3, txtMotivo.getText().trim());
                    pst.setString(4, txtDiagnostico.getText().trim());
                    pst.setString(5, txtTratamiento.getText().trim());
                    pst.setString(6, txtVeterinario.getText().trim());
                    pst.setInt(7, precio);
                    pst.setInt(8, descuento);

                    pst.executeUpdate();

                    lblMensaje.setText("Consulta registrada correctamente.");

                    cbMascota.setValue(null);
                    dpFecha.setValue(null);
                    txtMotivo.clear();
                    txtDiagnostico.clear();
                    txtTratamiento.clear();
                    txtVeterinario.clear();
                    txtPrecio.clear();
                    txtDescuento.setText("0");

                }

            } catch (NumberFormatException e) {
                lblMensaje.setText("Precio y descuento deben ser números enteros.");
            } catch (SQLException e) {
                lblMensaje.setText("Error al guardar consulta: " + e.getMessage());
                e.printStackTrace();
            }
        });

        btnVolver.setOnAction(event -> {
            HelloApplication.mostrarMenu(stage);
        });

        VBox contenedor = new VBox(
                15,
                titulo,
                formulario,
                btnGuardar,
                btnVolver,
                lblMensaje
        );

        contenedor.setPadding(new Insets(25));

        ScrollPane scroll = new ScrollPane(contenedor);
        scroll.setFitToWidth(true);

        Scene scene = new Scene(scroll, 500, 650);

        stage.setTitle("Registrar Consulta");
        stage.setScene(scene);
        stage.show();
    }
}




