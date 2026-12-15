
package com.example.veterinaria_nolotraigasaqui.views;

import com.example.veterinaria_nolotraigasaqui.HelloApplication;
import com.example.veterinaria_nolotraigasaqui.controller.DatabaseConnection;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VerPaciente {

    public void pantallaFormualario(Stage stage) {

        ObservableList<PacienteTabla> lista =
                FXCollections.observableArrayList();

        TableView<PacienteTabla> tabla = new TableView<>();

        TableColumn<PacienteTabla, Integer> colId =
                new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<PacienteTabla, String> colNombre =
                new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        TableColumn<PacienteTabla, String> colEspecie =
                new TableColumn<>("Especie");
        colEspecie.setCellValueFactory(new PropertyValueFactory<>("especie"));

        TableColumn<PacienteTabla, String> colRaza =
                new TableColumn<>("Raza");
        colRaza.setCellValueFactory(new PropertyValueFactory<>("raza"));

        TableColumn<PacienteTabla, Integer> colEdad =
                new TableColumn<>("Edad");
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));

        TableColumn<PacienteTabla, String> colGenero =
                new TableColumn<>("Género");
        colGenero.setCellValueFactory(new PropertyValueFactory<>("genero"));

        TableColumn<PacienteTabla, Integer> colPeso =
                new TableColumn<>("Peso");
        colPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));

        TableColumn<PacienteTabla, String> colEstado =
                new TableColumn<>("Estado");
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        TableColumn<PacienteTabla, String> colRut =
                new TableColumn<>("RUT Dueño");
        colRut.setCellValueFactory(new PropertyValueFactory<>("rutDueno"));

        TableColumn<PacienteTabla, Integer> colPrecio =
                new TableColumn<>("Precio");
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));

        tabla.getColumns().addAll(
                colId, colNombre, colEspecie, colRaza,
                colEdad, colGenero, colPeso, colEstado,
                colRut, colPrecio
        );

        Label lblMensaje = new Label();


        String sql = "SELECT id, nombre, especie, raza, edad, genero, "
                + "peso, estado, rut_dueno, precio FROM mascotas";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                PacienteTabla paciente = new PacienteTabla(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("especie"),
                        rs.getString("raza"),
                        rs.getInt("edad"),
                        rs.getString("genero"),
                        rs.getInt("peso"),
                        rs.getString("estado"),
                        rs.getString("rut_dueno"),
                        rs.getInt("precio")
                );

                lista.add(paciente);
            }

            lblMensaje.setText("Pacientes encontrados: " + lista.size());

        } catch (SQLException e) {
            lblMensaje.setText("Error al cargar pacientes: " + e.getMessage());
            e.printStackTrace();
        }

        tabla.setItems(lista);

        Button btnVolver = new Button("Volver");
        btnVolver.setOnAction(event -> {
            HelloApplication.mostrarMenu(stage);
        });

        VBox contenedor = new VBox(15,
                new Label("Pacientes Registrados"),
                tabla,
                lblMensaje,
                btnVolver
        );

        contenedor.setPadding(new Insets(20));

        Scene scene = new Scene(contenedor, 1100, 550);

        stage.setTitle("Ver Pacientes");
        stage.setScene(scene);
        stage.show();
    }


    public static class PacienteTabla {

        private int id;
        private String nombre;
        private String especie;
        private String raza;
        private int edad;
        private String genero;
        private int peso;
        private String estado;
        private String rutDueno;
        private int precio;

        public PacienteTabla(int id, String nombre, String especie,
                             String raza, int edad, String genero,
                             int peso, String estado, String rutDueno,
                             int precio) {

            this.id = id;
            this.nombre = nombre;
            this.especie = especie;
            this.raza = raza;
            this.edad = edad;
            this.genero = genero;
            this.peso = peso;
            this.estado = estado;
            this.rutDueno = rutDueno;
            this.precio = precio;
        }

        public int getId() { return id; }
        public String getNombre() { return nombre; }
        public String getEspecie() { return especie; }
        public String getRaza() { return raza; }
        public int getEdad() { return edad; }
        public String getGenero() { return genero; }
        public int getPeso() { return peso; }
        public String getEstado() { return estado; }
        public String getRutDueno() { return rutDueno; }
        public int getPrecio() { return precio; }
    }
}




