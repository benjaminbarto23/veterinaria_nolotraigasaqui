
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

public class CrearPaciente {

    public void pantallaFormualario(Stage stage) {

        Label titulo = new Label("Registrar Paciente");

        TextField txtNombre = new TextField();
        TextField txtRaza = new TextField();
        TextField txtEdad = new TextField();
        TextField txtPeso = new TextField();
        TextField txtRutDueno = new TextField();
        TextField txtPrecio = new TextField();

        txtPrecio.setEditable(false);
        txtPrecio.setPromptText("Se calcula automáticamente");

        ComboBox<String> cbEspecie = new ComboBox<>();
        cbEspecie.getItems().addAll("Perro", "Gato", "Ave");

        ComboBox<String> cbGenero = new ComboBox<>();
        cbGenero.getItems().addAll("Macho", "Hembra");

        ComboBox<String> cbTipo = new ComboBox<>();
        cbTipo.getItems().addAll("Normal", "Urgencia");

        ComboBox<String> cbTamano = new ComboBox<>();
        cbTamano.getItems().addAll("Pequeño", "Mediano", "Grande");

        ComboBox<String> cbActividad = new ComboBox<>();
        cbActividad.getItems().addAll("Bajo", "Medio", "Alto");

        ComboBox<String> cbEstiloVida = new ComboBox<>();
        cbEstiloVida.getItems().addAll("Indoor", "Outdoor");

        ComboBox<String> cbPelaje = new ComboBox<>();
        cbPelaje.getItems().addAll("Corto", "Medio", "Largo");

        TextField txtTamanoCm = new TextField();

        ComboBox<String> cbComida = new ComboBox<>();
        cbComida.getItems().addAll("Semillas", "Carne");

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

        formulario.add(new Label("Precio consulta:"), 0, 8);
        formulario.add(txtPrecio, 1, 8);

        GridPane datosEspecificos = new GridPane();
        datosEspecificos.setHgap(10);
        datosEspecificos.setVgap(10);

        cbEspecie.setOnAction(event -> {

            datosEspecificos.getChildren().clear();

            cbTamano.setValue(null);
            cbActividad.setValue(null);
            cbEstiloVida.setValue(null);
            cbPelaje.setValue(null);
            cbComida.setValue(null);
            txtTamanoCm.clear();
            txtPrecio.clear();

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

        // Calcular precio automáticamente

        Runnable calcularPrecio = () -> {

            String especie = cbEspecie.getValue();

            if (especie == null) {
                return;
            }

            int precio = 0;

            if (especie.equals("Perro")) {

                precio = 15000;

                if ("Grande".equals(cbTamano.getValue())) {
                    precio += 5000;
                } else if ("Pequeño".equals(cbTamano.getValue())) {
                    precio -= 3000;
                }

            } else if (especie.equals("Gato")) {

                precio = 16000;

                if ("Outdoor".equals(cbEstiloVida.getValue())) {
                    precio += 4000;
                }

            } else if (especie.equals("Ave")) {

                precio = 20000;

                try {
                    int cm = Integer.parseInt(txtTamanoCm.getText());

                    if (cm > 40) {
                        precio += 5000;
                    }

                } catch (NumberFormatException e) {
                    txtPrecio.clear();
                    return;
                }
            }

            txtPrecio.setText(String.valueOf(precio));
        };

        cbTamano.setOnAction(event -> calcularPrecio.run());
        cbEstiloVida.setOnAction(event -> calcularPrecio.run());

        txtTamanoCm.textProperty().addListener(
                (observable, anterior, nuevo) -> calcularPrecio.run()
        );

        Label lblMensaje = new Label();

        Button btnGuardar = new Button("Guardar");
        Button btnVolver = new Button("Volver");

        btnVolver.setOnAction(event ->
                HelloApplication.mostrarMenu(stage)
        );

        btnGuardar.setOnAction(event -> {

            try {

                String nombre = txtNombre.getText().trim();
                String especie = cbEspecie.getValue();
                String raza = txtRaza.getText().trim();
                String genero = cbGenero.getValue();
                String rut = txtRutDueno.getText().trim();
                String tipo = cbTipo.getValue();

                if (nombre.isEmpty() || especie == null ||
                        raza.isEmpty() || genero == null ||
                        rut.isEmpty() || tipo == null ||
                        txtEdad.getText().trim().isEmpty() ||
                        txtPeso.getText().trim().isEmpty()) {

                    lblMensaje.setText("Completa todos los campos.");
                    return;
                }

                int edad = Integer.parseInt(txtEdad.getText().trim());
                int peso = Integer.parseInt(txtPeso.getText().trim());

                if (edad < 0 || edad > 40 ||
                        peso < 1 || peso > 100) {

                    lblMensaje.setText("Edad o peso fuera de rango.");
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

                    if (txtTamanoCm.getText().trim().isEmpty()) {
                        lblMensaje.setText("Ingresa el tamaño del ave.");
                        return;
                    }

                    tamanoCm = Integer.parseInt(txtTamanoCm.getText().trim());
                    comida = cbComida.getValue();

                    if (tamanoCm < 5 || tamanoCm > 150 ||
                            comida == null) {

                        lblMensaje.setText("Revisa los datos del ave.");
                        return;
                    }
                }

                calcularPrecio.run();

                int precio = Integer.parseInt(txtPrecio.getText());

                try (Connection con = DatabaseConnection.getConnection()) {

                    // Verificar que el dueño exista

                    String buscarDueno =
                            "SELECT rut FROM duenos WHERE rut = ?";

                    try (PreparedStatement pst =
                                 con.prepareStatement(buscarDueno)) {

                        pst.setString(1, rut);

                        try (ResultSet rs = pst.executeQuery()) {

                            if (!rs.next()) {
                                lblMensaje.setText(
                                        "El dueño no está registrado."
                                );
                                return;
                            }
                        }
                    }

                    // Máximo 3 mascotas por dueño

                    String contarDueno =
                            "SELECT COUNT(*) FROM mascotas WHERE rut_dueno = ?";

                    try (PreparedStatement pst =
                                 con.prepareStatement(contarDueno)) {

                        pst.setString(1, rut);

                        try (ResultSet rs = pst.executeQuery()) {

                            if (rs.next() && rs.getInt(1) >= 3) {

                                lblMensaje.setText(
                                        "El dueño ya tiene 3 mascotas registradas."
                                );
                                return;
                            }
                        }
                    }

                    // Capacidad máxima por especie sin alta médica

                    int limite = especie.equals("Perro") ? 3 :
                            especie.equals("Gato") ? 4 : 3;

                    String contarEspecie =
                            "SELECT COUNT(*) FROM mascotas " +
                                    "WHERE especie = ? AND estado <> 'alta medica'";

                    try (PreparedStatement pst =
                                 con.prepareStatement(contarEspecie)) {

                        pst.setString(1, especie);

                        try (ResultSet rs = pst.executeQuery()) {

                            if (rs.next() && rs.getInt(1) >= limite) {

                                lblMensaje.setText(
                                        "Se alcanzó la capacidad máxima de " +
                                                especie + "."
                                );
                                return;
                            }
                        }
                    }

                    // Registrar mascota

                    String sql = "INSERT INTO mascotas " +
                            "(nombre, especie, raza, edad, genero, peso, tipo, " +
                            "tamano, nivel_actividad, estilo_vida, tipo_pelaje, " +
                            "tipo_comida, precio, rut_dueno, tamano_cm) " +
                            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

                    try (PreparedStatement pst =
                                 con.prepareStatement(sql)) {

                        pst.setString(1, nombre);
                        pst.setString(2, especie);
                        pst.setString(3, raza);
                        pst.setInt(4, edad);
                        pst.setString(5, genero);
                        pst.setInt(6, peso);
                        pst.setString(7, tipo);
                        pst.setString(8, tamano);
                        pst.setString(9, actividad);
                        pst.setString(10, estiloVida);
                        pst.setString(11, pelaje);
                        pst.setString(12, comida);
                        pst.setInt(13, precio);
                        pst.setString(14, rut);

                        if (tamanoCm == null) {
                            pst.setNull(15, java.sql.Types.INTEGER);
                        } else {
                            pst.setInt(15, tamanoCm);
                        }

                        pst.executeUpdate();
                    }

                    lblMensaje.setText(
                            "Paciente registrado correctamente. Precio: $" + precio
                    );

                }

            } catch (NumberFormatException e) {

                lblMensaje.setText(
                        "Edad, peso y tamaño deben ser números válidos."
                );

            } catch (SQLException e) {

                lblMensaje.setText("Error al guardar: " + e.getMessage());
                e.printStackTrace();
            }
        });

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





