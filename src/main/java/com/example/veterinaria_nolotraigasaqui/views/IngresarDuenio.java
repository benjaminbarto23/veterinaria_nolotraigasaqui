
package com.example.veterinaria_nolotraigasaqui.views;

import com.example.veterinaria_nolotraigasaqui.HelloApplication;
import com.example.veterinaria_nolotraigasaqui.controller.DatabaseConnection;


import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class IngresarDuenio {

    public void pantallaDuenio(Stage stage) {


        Label titulo = new Label("Registrar Dueño");


        TextField txtRut = new TextField();
        txtRut.setPromptText("Ejemplo: 12345678-9");

        TextField txtNombre = new TextField();
        txtNombre.setPromptText("Nombre completo");

        TextField txtTelefono = new TextField();
        txtTelefono.setPromptText("Ejemplo: 912345678");


        Button btnGuardar = new Button("Guardar dueño");
        Button btnVolver = new Button("Volver");

        Label lblMensaje = new Label();

        btnVolver.setOnAction(event -> {
            HelloApplication.mostrarMenu(stage);
        });

        GridPane formulario = new GridPane();
        formulario.setHgap(10);
        formulario.setVgap(15);

        formulario.add(new Label("RUT:"), 0, 0);
        formulario.add(txtRut, 1, 0);

        formulario.add(new Label("Nombre:"), 0, 1);
        formulario.add(txtNombre, 1, 1);

        formulario.add(new Label("Teléfono:"), 0, 2);
        formulario.add(txtTelefono, 1, 2);


        btnGuardar.setOnAction(event -> {

            String rut = txtRut.getText().trim();
            String nombre = txtNombre.getText().trim();
            String telefono = txtTelefono.getText().trim();

            if (rut.isEmpty() || nombre.isEmpty() || telefono.isEmpty()) {
                lblMensaje.setText("Completa todos los campos.");
                return;
            }

            String sql = "INSERT INTO duenos (rut, nombre_completo, telefono) VALUES (?, ?, ?)";

            try (Connection con = DatabaseConnection.getConnection();
                 PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, rut);
                pst.setString(2, nombre);
                pst.setString(3, telefono);

                pst.executeUpdate();

                lblMensaje.setText("¡Dueño registrado correctamente!");

                txtRut.clear();
                txtNombre.clear();
                txtTelefono.clear();

            } catch (SQLException e) {
                lblMensaje.setText("Error al registrar dueño.");
                e.printStackTrace();
            }
        });


        btnVolver.setOnAction(event -> {
            HelloApplication.mostrarMenu(stage);
        });

        VBox boxPrincipal = new VBox(
                20,
                titulo,
                formulario,
                btnGuardar,
                btnVolver,
                lblMensaje
        );

        boxPrincipal.setAlignment(Pos.CENTER);
        boxPrincipal.setPadding(new Insets(30));

        Scene scene = new Scene(boxPrincipal, 450, 350);

        stage.setTitle("Registrar Dueño");
        stage.setScene(scene);
        stage.show();
    }
}

