
package com.example.veterinaria_nolotraigasaqui.views;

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

public class CrearPaciente {

    public void pantallaFormualario(Stage stage) {

        Label titulo = new Label("Registrar Paciente");

        // Datos generales
        TextField txtNombre = new TextField();
        TextField txtRaza = new TextField();
        TextField txtEdad = new TextField();
        TextField txtPeso = new TextField();
        TextField txtRutDueno = new TextField();
        TextField txtPrecio = new TextField();

        ComboBox<String> cbEspecie = new ComboBox<>();
        cbEspecie.getItems().addAll("Perro", "Gato", "Ave");

        ComboBox<String> cbGenero = new ComboBox<>();
        cbGenero.getItems().addAll("Macho", "Hembra");

        ComboBox<String> cbTipo = new ComboBox<>();
        cbTipo.getItems().addAll("Normal", "Urgencia");

        // Datos de perros
        ComboBox<String> cbTamano = new ComboBox<>();
        cbTamano.getItems().addAll("Pequeño", "Mediano", "Grande");

        ComboBox<String> cbActividad = new ComboBox<>();
        cbActividad.getItems().addAll("Bajo", "Medio", "Alto");

        // Datos de gatos
        ComboBox<String> cbEstiloVida = new ComboBox<>();
        cbEstiloVida.getItems().addAll("Indoor", "Outdoor");

        ComboBox<String> cbPelaje = new ComboBox<>();
        cbPelaje.getItems().addAll("Corto", "Medio", "Largo");

        // Datos de aves
        TextField txtTamanoCm = new TextField();

        ComboBox<String> cbComida = new ComboBox<>();
        cbComida.getItems().addAll("Semillas", "Carne");

        // Formulario
        GridPane formulario = new GridPane();
        formulario.setHgap(10);
        formulario.setVgap(10);

        formulario.add(new Label("Nombre:"), 0, 0);
        formulario.add(txtNombre, 1, 0);

        formulario.add(new Label("Especie:"), 0, 1);
        formulario.add(cbEspecie, 1, 1);

        formulario.add(new Label("Raza:"), 0, 2);
        formulario.add(txtRaza, 1, 2);

        formulario.add(new Label("Edad:"), 0, 3);
        formulario.add(txtEdad, 1, 3);

        formulario.add(new Label("Género:"), 0, 4);
        formulario.add(cbGenero, 1, 4);

        formulario.add(new Label("Peso:"), 0, 5);
        formulario.add(txtPeso, 1, 5);

        formulario.add(new Label("RUT dueño:"), 0, 6);
        formulario.add(txtRutDueno, 1, 6);

        formulario.add(new Label("Tipo:"), 0, 7);
        formulario.add(cbTipo, 1, 7);

        formulario.add(new Label("Precio:"), 0, 8);
        formulario.add(txtPrecio, 1, 8);

        // Datos específicos
        GridPane datosEspecificos = new GridPane();
        datosEspecificos.setHgap(10);
        datosEspecificos.setVgap(10);

        cbEspecie.setOnAction(event -> {

            datosEspecificos.getChildren().clear();

            if (cbEspecie.getValue().equals("Perro")) {
                datosEspecificos.add(new Label("Tamaño:"), 0, 0);
                datosEspecificos.add(cbTamano, 1, 0);

                datosEspecificos.add(new Label("Actividad:"), 0, 1);
                datosEspecificos.add(cbActividad, 1, 1);

            } else if (cbEspecie.getValue().equals("Gato")) {
                datosEspecificos.add(new Label("Estilo de vida:"), 0, 0);
                datosEspecificos.add(cbEstiloVida, 1, 0);

                datosEspecificos.add(new Label("Pelaje:"), 0, 1);
                datosEspecificos.add(cbPelaje, 1, 1);

            } else if (cbEspecie.getValue().equals("Ave")) {
                datosEspecificos.add(new Label("Tamaño en cm:"), 0, 0);
                datosEspecificos.add(txtTamanoCm, 1, 0);

                datosEspecificos.add(new Label("Comida:"), 0, 1);
                datosEspecificos.add(cbComida, 1, 1);
            }
        });

        Label lblMensaje = new Label();

        Button btnGuardar = new Button("Guardar");
        Button btnVolver = new Button("Volver");

        // Guardar en MySQL
        btnGuardar.setOnAction(event -> {

            try {

                String nombre = txtNombre.getText();
                String especie = cbEspecie.getValue();
                String raza = txtRaza.getText();
                int edad = Integer.parseInt(txtEdad.getText());
                String genero = cbGenero.getValue();
                int peso = Integer.parseInt(txtPeso.getText());
                String rut = txtRutDueno.getText();
                String tipo = cbTipo.getValue();
                int precio = Integer.parseInt(txtPrecio.getText());

                if (nombre.isEmpty() || especie == null || raza.isEmpty()
                        || genero == null || rut.isEmpty() || tipo == null) {
                    lblMensaje.setText("Completa todos los campos.");
                    return;
                }

                if (edad < 0 || edad > 40 || peso < 1 || peso > 100 || precio < 0) {
                    lblMensaje.setText("Revisa edad, peso o precio.");
                    return;
                }

                String tamano = null;
                String actividad = null;
                String estiloVida = null;
                String pelaje = null;
                String comida = null;
                Integer tamanoCm = null;

                if (especie.equals("Perro")) {

                    tamano = cbTamano.getValue();
                    actividad = cbActividad.getValue();

                    if (tamano == null || actividad == null) {
                        lblMensaje.setText("Completa los datos del perro.");
                        return;
                    }

                } else if (especie.equals("Gato")) {

                    estiloVida = cbEstiloVida.getValue();
                    pelaje = cbPelaje.getValue();

                    if (estiloVida == null || pelaje == null) {
                        lblMensaje.setText("Completa los datos del gato.");
                        return;
                    }

                } else if (especie.equals("Ave")) {

                    tamanoCm = Integer.parseInt(txtTamanoCm.getText());
                    comida = cbComida.getValue();

                    if (tamanoCm < 5 || tamanoCm > 150 || comida == null) {
                        lblMensaje.setText("Revisa los datos del ave.");
                        return;
                    }
                }

                try (Connection con = DatabaseConnection.getConnection()) {

                    // Comprobar dueño
                    PreparedStatement buscar = con.prepareStatement(
                            "SELECT rut FROM duenos WHERE rut = ?"
                    );

                    buscar.setString(1, rut);
                    ResultSet resultado = buscar.executeQuery();

                    if (!resultado.next()) {
                        lblMensaje.setText("El dueño no está registrado.");
                        return;
                    }

                    // Registrar mascota
                    String sql = "INSERT INTO mascotas "
                            + "(nombre, especie, raza, edad, genero, peso, tipo, "
                            + "tamano, nivel_actividad, estilo_vida, tipo_pelaje, "
                            + "tipo_comida, precio, rut_dueno, tamano_cm) "
                            + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

                    PreparedStatement insertar = con.prepareStatement(sql);

                    insertar.setString(1, nombre);
                    insertar.setString(2, especie);
                    insertar.setString(3, raza);
                    insertar.setInt(4, edad);
                    insertar.setString(5, genero);
                    insertar.setInt(6, peso);
                    insertar.setString(7, tipo);
                    insertar.setString(8, tamano);
                    insertar.setString(9, actividad);
                    insertar.setString(10, estiloVida);
                    insertar.setString(11, pelaje);
                    insertar.setString(12, comida);
                    insertar.setInt(13, precio);
                    insertar.setString(14, rut);

                    if (tamanoCm == null) {
                        insertar.setNull(15, java.sql.Types.INTEGER);
                    } else {
                        insertar.setInt(15, tamanoCm);
                    }

                    insertar.executeUpdate();

                    lblMensaje.setText("Paciente registrado correctamente.");

                }

            } catch (NumberFormatException e) {
                lblMensaje.setText("Edad, peso, precio y tamaño deben ser números.");
            } catch (SQLException e) {
                lblMensaje.setText("Error al guardar: " + e.getMessage());
                e.printStackTrace();
            }
        });

        btnVolver.setOnAction(event -> stage.close());

        VBox contenedor = new VBox(
                10,
                titulo,
                formulario,
                new Label("Datos según especie"),
                datosEspecificos,
                btnGuardar,
                btnVolver,
                lblMensaje
        );

        contenedor.setPadding(new Insets(20));

        ScrollPane scroll = new ScrollPane(contenedor);
        scroll.setFitToWidth(true);

        Scene scene = new Scene(scroll, 500, 650);

        stage.setTitle("Crear Paciente");
        stage.setScene(scene);
        stage.show();
    }
}



