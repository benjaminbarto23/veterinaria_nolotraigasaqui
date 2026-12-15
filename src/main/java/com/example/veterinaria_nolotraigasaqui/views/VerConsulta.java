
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

        // ID consulta
        TableColumn<ConsultaTabla, Integer> colId =
                new TableColumn<>("ID Consulta");
        colId.setCellValueFactory(
                new PropertyValueFactory<>("id"));

        // Mascota
        TableColumn<ConsultaTabla, String> colMascota =
                new TableColumn<>("Mascota");
        colMascota.setCellValueFactory(
                new PropertyValueFactory<>("nombreMascota"));

        // Especie
        TableColumn<ConsultaTabla, String> colEspecie =
                new TableColumn<>("Especie");
        colEspecie.setCellValueFactory(
                new PropertyValueFactory<>("especie"));

        // Dueño
        TableColumn<ConsultaTabla, String> colDuenio =
                new TableColumn<>("Nombre del dueño");
        colDuenio.setCellValueFactory(
                new PropertyValueFactory<>("nombreDuenio"));

        // RUT
        TableColumn<ConsultaTabla, String> colRut =
                new TableColumn<>("RUT dueño");
        colRut.setCellValueFactory(
                new PropertyValueFactory<>("rutDuenio"));

        // Teléfono
        TableColumn<ConsultaTabla, String> colTelefono =
                new TableColumn<>("Teléfono dueño");
        colTelefono.setCellValueFactory(
                new PropertyValueFactory<>("telefonoDuenio"));

        // Fecha
        TableColumn<ConsultaTabla, Date> colFecha =
                new TableColumn<>("Fecha");
        colFecha.setCellValueFactory(
                new PropertyValueFactory<>("fecha"));

        // Motivo
        TableColumn<ConsultaTabla, String> colMotivo =
                new TableColumn<>("Motivo");
        colMotivo.setCellValueFactory(
                new PropertyValueFactory<>("motivo"));

        // Diagnóstico
        TableColumn<ConsultaTabla, String> colDiagnostico =
                new TableColumn<>("Diagnóstico");
        colDiagnostico.setCellValueFactory(
                new PropertyValueFactory<>("diagnostico"));

        // Tratamiento
        TableColumn<ConsultaTabla, String> colTratamiento =
                new TableColumn<>("Tratamiento");
        colTratamiento.setCellValueFactory(
                new PropertyValueFactory<>("tratamiento"));

        // Veterinario
        TableColumn<ConsultaTabla, String> colVeterinario =
                new TableColumn<>("Veterinario");
        colVeterinario.setCellValueFactory(
                new PropertyValueFactory<>("veterinario"));

        // Precio original
        TableColumn<ConsultaTabla, Integer> colPrecio =
                new TableColumn<>("Precio original");
        colPrecio.setCellValueFactory(
                new PropertyValueFactory<>("precio"));

        // Descuento
        TableColumn<ConsultaTabla, Integer> colDescuento =
                new TableColumn<>("Descuento (%)");
        colDescuento.setCellValueFactory(
                new PropertyValueFactory<>("descuento"));

        // Total descontado
        TableColumn<ConsultaTabla, Integer> colTotalDescuento =
                new TableColumn<>("Total descontado");
        colTotalDescuento.setCellValueFactory(
                new PropertyValueFactory<>("totalDescuento"));

        // Precio final
        TableColumn<ConsultaTabla, Integer> colPrecioFinal =
                new TableColumn<>("Precio final");
        colPrecioFinal.setCellValueFactory(
                new PropertyValueFactory<>("precioFinal"));

        tabla.getColumns().addAll(
                colId,
                colMascota,
                colEspecie,
                colDuenio,
                colRut,
                colTelefono,
                colFecha,
                colMotivo,
                colDiagnostico,
                colTratamiento,
                colVeterinario,
                colPrecio,
                colDescuento,
                colTotalDescuento,
                colPrecioFinal
        );

        // Ancho de columnas
        colId.setPrefWidth(85);
        colMascota.setPrefWidth(120);
        colEspecie.setPrefWidth(90);
        colDuenio.setPrefWidth(170);
        colRut.setPrefWidth(120);
        colTelefono.setPrefWidth(120);
        colFecha.setPrefWidth(100);
        colMotivo.setPrefWidth(150);
        colDiagnostico.setPrefWidth(150);
        colTratamiento.setPrefWidth(150);
        colVeterinario.setPrefWidth(130);
        colPrecio.setPrefWidth(110);
        colDescuento.setPrefWidth(110);
        colTotalDescuento.setPrefWidth(130);
        colPrecioFinal.setPrefWidth(110);

        Label lblMensaje = new Label();

        // Consulta SQL con relación entre consultas, mascotas y dueños
        String sql = "SELECT c.id, c.fecha, c.motivo, " +
                "c.diagnostico, c.tratamiento, c.veterinario, " +
                "c.precio, c.descuento, " +
                "m.nombre AS nombre_mascota, " +
                "m.especie AS especie, " +
                "d.nombre_completo AS nombre_duenio, " +
                "d.rut AS rut_duenio, " +
                "d.telefono AS telefono_duenio " +
                "FROM consultas c " +
                "INNER JOIN mascotas m ON c.id_mascota = m.id " +
                "INNER JOIN duenos d ON m.rut_dueno = d.rut " +
                "ORDER BY c.id DESC";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                int precio = rs.getInt("precio");
                int descuento = rs.getInt("descuento");

                ConsultaTabla consulta = new ConsultaTabla(
                        rs.getInt("id"),
                        rs.getString("nombre_mascota"),
                        rs.getString("especie"),
                        rs.getString("nombre_duenio"),
                        rs.getString("rut_duenio"),
                        rs.getString("telefono_duenio"),
                        rs.getDate("fecha"),
                        rs.getString("motivo"),
                        rs.getString("diagnostico"),
                        rs.getString("tratamiento"),
                        rs.getString("veterinario"),
                        precio,
                        descuento
                );

                lista.add(consulta);
            }

            tabla.setItems(lista);

            if (lista.isEmpty()) {
                lblMensaje.setText("No hay consultas registradas.");
            }

        } catch (SQLException e) {
            lblMensaje.setText("Error al cargar consultas: " + e.getMessage());
            e.printStackTrace();
        }

        // Botón eliminar
        Button btnEliminar = new Button("Eliminar consulta");

        btnEliminar.setOnAction(event -> {

            ConsultaTabla seleccionada =
                    tabla.getSelectionModel().getSelectedItem();

            if (seleccionada == null) {
                lblMensaje.setText("Selecciona una consulta para eliminar.");
                return;
            }

            String sqlEliminar =
                    "DELETE FROM consultas WHERE id = ?";

            try (Connection con = DatabaseConnection.getConnection();
                 PreparedStatement pst = con.prepareStatement(sqlEliminar)) {

                pst.setInt(1, seleccionada.getId());

                int filas = pst.executeUpdate();

                if (filas > 0) {
                    lista.remove(seleccionada);
                    lblMensaje.setText("Consulta eliminada correctamente.");
                }

            } catch (SQLException e) {
                lblMensaje.setText("Error al eliminar: " + e.getMessage());
                e.printStackTrace();
            }
        });

        // Botón volver
        Button btnVolver = new Button("Volver");

        btnVolver.setOnAction(event -> {
            HelloApplication.mostrarMenu(stage);
        });

        VBox contenedor = new VBox(
                15,
                titulo,
                tabla,
                btnEliminar,
                lblMensaje,
                btnVolver
        );

        contenedor.setPadding(new Insets(20));

        Scene scene = new Scene(contenedor, 1500, 650);

        stage.setTitle("Ver Consultas");
        stage.setScene(scene);
        stage.show();
    }

    // Clase para mostrar los datos
    public static class ConsultaTabla {

        private int id;
        private String nombreMascota;
        private String especie;
        private String nombreDuenio;
        private String rutDuenio;
        private String telefonoDuenio;
        private Date fecha;
        private String motivo;
        private String diagnostico;
        private String tratamiento;
        private String veterinario;
        private int precio;
        private int descuento;
        private int totalDescuento;
        private int precioFinal;

        public ConsultaTabla(
                int id,
                String nombreMascota,
                String especie,
                String nombreDuenio,
                String rutDuenio,
                String telefonoDuenio,
                Date fecha,
                String motivo,
                String diagnostico,
                String tratamiento,
                String veterinario,
                int precio,
                int descuento) {

            this.id = id;
            this.nombreMascota = nombreMascota;
            this.especie = especie;
            this.nombreDuenio = nombreDuenio;
            this.rutDuenio = rutDuenio;
            this.telefonoDuenio = telefonoDuenio;
            this.fecha = fecha;
            this.motivo = motivo;
            this.diagnostico = diagnostico;
            this.tratamiento = tratamiento;
            this.veterinario = veterinario;
            this.precio = precio;
            this.descuento = descuento;

            this.totalDescuento = (precio * descuento) / 100;
            this.precioFinal = precio - totalDescuento;
        }

        public int getId() {
            return id;
        }

        public String getNombreMascota() {
            return nombreMascota;
        }

        public String getEspecie() {
            return especie;
        }

        public String getNombreDuenio() {
            return nombreDuenio;
        }

        public String getRutDuenio() {
            return rutDuenio;
        }

        public String getTelefonoDuenio() {
            return telefonoDuenio;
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

        public int getTotalDescuento() {
            return totalDescuento;
        }

        public int getPrecioFinal() {
            return precioFinal;
        }
    }
}





