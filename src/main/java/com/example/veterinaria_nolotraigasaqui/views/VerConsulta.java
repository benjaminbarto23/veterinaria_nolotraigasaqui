
package com.example.veterinaria_nolotraigasaqui.views;

import com.example.veterinaria_nolotraigasaqui.HelloApplication;
import com.example.veterinaria_nolotraigasaqui.controller.DatabaseConnection;


import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

public class VerConsulta {

    public void pantallaVerConsulta(Stage stage) {

        Label titulo = new Label("Consultas Registradas");


        ObservableList<ConsultaTabla> lista =
                FXCollections.observableArrayList();


        TableView<ConsultaTabla> tabla = new TableView<>();


        TableColumn<ConsultaTabla, Integer> colId =
                new TableColumn<>("ID");
        colId.setCellValueFactory(
                new PropertyValueFactory<>("id"));

        TableColumn<ConsultaTabla, Integer> colMascota =
                new TableColumn<>("ID Mascota");
        colMascota.setCellValueFactory(
                new PropertyValueFactory<>("idMascota"));

        TableColumn<ConsultaTabla, Date> colFecha =
                new TableColumn<>("Fecha");
        colFecha.setCellValueFactory(
                new PropertyValueFactory<>("fecha"));

        TableColumn<ConsultaTabla, String> colMotivo =
                new TableColumn<>("Motivo");
        colMotivo.setCellValueFactory(
                new PropertyValueFactory<>("motivo"));

        TableColumn<ConsultaTabla, String> colDiagnostico =
                new TableColumn<>("Diagnóstico");
        colDiagnostico.setCellValueFactory(
                new PropertyValueFactory<>("diagnostico"));

        TableColumn<ConsultaTabla, String> colTratamiento =
                new TableColumn<>("Tratamiento");
        colTratamiento.setCellValueFactory(
                new PropertyValueFactory<>("tratamiento"));

        TableColumn<ConsultaTabla, String> colVeterinario =
                new TableColumn<>("Veterinario");
        colVeterinario.setCellValueFactory(
                new PropertyValueFactory<>("veterinario"));

        TableColumn<ConsultaTabla, Integer> colPrecio =
                new TableColumn<>("Precio");
        colPrecio.setCellValueFactory(
                new PropertyValueFactory<>("precio"));
        TableColumn<ConsultaTabla, Integer> colDescuento =
                new TableColumn<>("Descuento (%)");
        colDescuento.setCellValueFactory(
                new PropertyValueFactory<>("descuento"));


        tabla.getColumns().addAll(
                colId,
                colMascota,
                colFecha,
                colMotivo,
                colDiagnostico,
                colTratamiento,
                colVeterinario,
                colPrecio,
                colDescuento
        );


        String sql = "SELECT * FROM consultas";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                ConsultaTabla consulta = new ConsultaTabla(
                        rs.getInt("id"),
                        rs.getInt("id_mascota"),
                        rs.getDate("fecha"),
                        rs.getString("motivo"),
                        rs.getString("diagnostico"),
                        rs.getString("tratamiento"),
                        rs.getString("veterinario"),
                        rs.getInt("precio"),
                        rs.getInt("descuento")
                );

                lista.add(consulta);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        tabla.setItems(lista);

        Button btnVolver = new Button("Volver");
        btnVolver.setOnAction(event -> stage.close());

        VBox contenedor = new VBox(
                15,
                titulo,
                tabla,
                btnVolver
        );
        btnVolver.setOnAction(event -> {
            HelloApplication.mostrarMenu(stage);
        });

        contenedor.setPadding(new Insets(20));

        Scene scene = new Scene(contenedor, 1100, 550);

        stage.setTitle("Ver Consultas");
        stage.setScene(scene);
        stage.show();
    }


    public static class ConsultaTabla {

        private int id;
        private int idMascota;
        private Date fecha;
        private String motivo;
        private String diagnostico;
        private String tratamiento;
        private String veterinario;
        private int precio;
        private int descuento;

        public ConsultaTabla(int id, int descuento, int precio, String veterinario, String tratamiento, String motivo, String diagnostico, Date fecha, int idMascota) {
            this.id = id;
            this.descuento = descuento;
            this.precio = precio;
            this.veterinario = veterinario;
            this.tratamiento = tratamiento;
            this.motivo = motivo;
            this.diagnostico = diagnostico;
            this.fecha = fecha;
            this.idMascota = idMascota;
        }

        public ConsultaTabla(int id, int idMascota, Date fecha, String motivo, String diagnostico, String tratamiento, String veterinario, int precio, int descuento) {
        }

        public int getId() {
            return id;
        }

        public int getIdMascota() {
            return idMascota;
        }

        public Date getFecha() {
            return fecha;
        }

        public String getMotivo() {
            return motivo;
        }

        public String getDiagnostico() {
            return diagnostico;
        }

        public String getTratamiento() {
            return tratamiento;
        }

        public String getVeterinario() {
            return veterinario;
        }

        public int getPrecio() {
            return precio;
        }

        public int getDescuento() {
            return descuento;
        }
        public int calcularPrecioFinal(int precioBase, int porcentajeDescuento) {
            int rebaja = (precioBase * porcentajeDescuento) / 28;
            return precioBase - rebaja;
        }
    }
}

