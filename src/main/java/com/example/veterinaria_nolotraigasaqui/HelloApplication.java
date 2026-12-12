package com.example.veterinaria_nolotraigasaqui;
import com.example.veterinaria_nolotraigasaqui.DatabaseConnection.DatabaseConnection;
import com.example.veterinaria_nolotraigasaqui.model.Mascotas;
import com.example.veterinaria_nolotraigasaqui.model.Usuario; // Asegúrate de tener esta clase
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HelloApplication extends Application {
    TextField textFieldId = new TextField();
    TextField textFieldNombre = new TextField();
    TextField textFieldEspecie = new TextField();
    TextField textFieldRaza = new TextField();
    TextField textFieldEdad = new TextField();
    TextField textFieldGenero = new TextField();
    TextField textFieldNombreDueno = new TextField();
    TextField textFieldTelefonoDueno = new TextField();
    TextField textFieldPeso = new TextField();
    TextField textFieldEstado = new TextField();
    TextField textFieldTipo = new TextField();
    TextField textFieldTamano = new TextField();
    TextField textFieldNivelActividad = new TextField();
    TextField textFieldTipoPelaje = new TextField();
    TextField textFieldTipoComida = new TextField();
    TextField textFieldRutDueno = new TextField();

    @Override
    public void start(Stage stage) throws IOException {

        Label lblUsuario = new Label("Usuario");
        TextField textFieldUsuario = new TextField();
        Label lblPassword = new Label("Password");
        PasswordField passwordField = new PasswordField();
        Button btnLogin = new Button("Login");

        VBox loginVBox = new VBox(10, lblUsuario, textFieldUsuario, lblPassword, passwordField, btnLogin);
        loginVBox.setPadding(new Insets(35));

        btnLogin.setOnAction(event -> {
            try (Connection connection = DatabaseConnection.getConnection()) {
                String sql = "SELECT * FROM usuarios WHERE nombre = ? AND password = ?";
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                preparedStatement.setString(1, textFieldUsuario.getText());
                preparedStatement.setString(2, passwordField.getText());
                ResultSet resultSet = preparedStatement.executeQuery();

                if (resultSet.next()) {
                    Usuario usuario = new Usuario(
                            resultSet.getInt("id"),
                            resultSet.getString("nombre"),
                            resultSet.getString("password")
                    );
                    stage.close();
                    ventanaMascotas(usuario);
                } else {
                    Alert alert = new Alert(Alert.AlertType.ERROR, "Usuario o password incorrectos");
                    alert.show();
                }
            } catch (SQLException e) {
                e.printStackTrace();
                Alert alert = new Alert(Alert.AlertType.ERROR, "Error de conexión: " + e.getMessage());
                alert.show();
            }
        });

        Scene scene = new Scene(loginVBox, 320, 280);
        stage.setTitle("Login - Veterinaria");
        stage.setScene(scene);
        stage.show();
    }

    public void ventanaMascotas(Usuario usuario) {

        ObservableList<Mascotas> listaMascotas = FXCollections.observableArrayList();
        TableView<Mascotas> tableMascotas = new TableView<>();

        TableColumn<Mascotas, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Mascotas, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        TableColumn<Mascotas, String> colEspecie = new TableColumn<>("Especie");
        colEspecie.setCellValueFactory(new PropertyValueFactory<>("especie"));

        TableColumn<Mascotas, String> colRaza = new TableColumn<>("Raza");
        colRaza.setCellValueFactory(new PropertyValueFactory<>("raza"));

        TableColumn<Mascotas, Integer> colEdad = new TableColumn<>("Edad");
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));

        TableColumn<Mascotas, String> colGenero = new TableColumn<>("Género");
        colGenero.setCellValueFactory(new PropertyValueFactory<>("genero"));

        TableColumn<Mascotas, String> colNombreDueno = new TableColumn<>("Dueño");
        colNombreDueno.setCellValueFactory(new PropertyValueFactory<>("nombredueno"));

        TableColumn<Mascotas, String> colTelefono = new TableColumn<>("Teléfono");
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefonodueno"));

        TableColumn<Mascotas, Integer> colPeso = new TableColumn<>("Peso");
        colPeso.setCellValueFactory(new PropertyValueFactory<>("peso"));

        TableColumn<Mascotas, String> colEstado = new TableColumn<>("Estado");
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        tableMascotas.getColumns().addAll(
                colId, colNombre, colEspecie, colRaza, colEdad, colGenero,
                colNombreDueno, colTelefono, colPeso, colEstado
        );

        tableMascotas.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        tableMascotas.setPrefWidth(900);
        tableMascotas.setPrefHeight(400);

        cargarTabla(listaMascotas);
        tableMascotas.setItems(listaMascotas);

        textFieldId.setDisable(true);
        textFieldId.setPromptText("ID (automático)");

        VBox formVBox = new VBox(8,
                new Label("ID"), textFieldId,
                new Label("Nombre"), textFieldNombre,
                new Label("Especie"), textFieldEspecie,
                new Label("Raza"), textFieldRaza,
                new Label("Edad"), textFieldEdad,
                new Label("Género"), textFieldGenero,
                new Label("Nombre Dueño"), textFieldNombreDueno,
                new Label("Teléfono Dueño"), textFieldTelefonoDueno,
                new Label("Peso"), textFieldPeso,
                new Label("Estado"), textFieldEstado,
                new Label("Tipo"), textFieldTipo,
                new Label("Tamaño"), textFieldTamano,
                new Label("Nivel de Actividad"), textFieldNivelActividad,
                new Label("Tipo de Pelaje"), textFieldTipoPelaje,
                new Label("Tipo de Comida"), textFieldTipoComida,
                new Label("RUT Dueño"), textFieldRutDueno
        );
        formVBox.setPadding(new Insets(15));
        formVBox.setPrefWidth(280);

        tableMascotas.setOnMouseClicked(event -> {
            Mascotas m = tableMascotas.getSelectionModel().getSelectedItem();
            if (m != null) {
                textFieldId.setText(String.valueOf(m.getId()));
                textFieldNombre.setText(m.getNombre());
                textFieldEspecie.setText(m.getEspecie());
                textFieldRaza.setText(m.getRaza());
                textFieldEdad.setText(String.valueOf(m.getEdad()));
                textFieldGenero.setText(m.getGenero());
                textFieldNombreDueno.setText(m.getNombredueno());
                textFieldTelefonoDueno.setText(m.getTelefonodueno());
                textFieldPeso.setText(String.valueOf(m.getPeso()));
                textFieldEstado.setText(m.getEstado());
                textFieldTipo.setText(m.getTipo());
                textFieldTamano.setText(m.getTamano());
                textFieldNivelActividad.setText(m.getNiveldeactividad());
                textFieldTipoPelaje.setText(m.getTipodepelaje());
                textFieldTipoComida.setText(m.getTipodecomida());
                textFieldRutDueno.setText(m.getRutdeldueno());
            }
        });

        Button btnAdd = new Button("Agregar");
        Button btnUpdate = new Button("Actualizar");
        Button btnDelete = new Button("Eliminar");
        Button btnLimpiar = new Button("Limpiar");

        HBox botonesHBox = new HBox(10, btnAdd, btnUpdate, btnDelete, btnLimpiar);
        botonesHBox.setPadding(new Insets(10));

        btnAdd.setOnAction(event -> {
            try (Connection connection = DatabaseConnection.getConnection()) {
                String sql = "INSERT INTO mascotas (nombre, especie, raza, edad, genero, nombredueno, telefonodueno, peso, estado, tipo, tamano, niveldeactividad, tipodepelaje, tipodecomida, rutdeldueno) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

                PreparedStatement ps = connection.prepareStatement(sql);
                ps.setString(1, textFieldNombre.getText());
                ps.setString(2, textFieldEspecie.getText());
                ps.setString(3, textFieldRaza.getText());
                ps.setInt(4, Integer.parseInt(textFieldEdad.getText()));
                ps.setString(5, textFieldGenero.getText());
                ps.setString(6, textFieldNombreDueno.getText());
                ps.setString(7, textFieldTelefonoDueno.getText());
                ps.setInt(8, Integer.parseInt(textFieldPeso.getText()));
                ps.setString(9, textFieldEstado.getText());
                ps.setString(10, textFieldTipo.getText());
                ps.setString(11, textFieldTamano.getText());
                ps.setString(12, textFieldNivelActividad.getText());
                ps.setString(13, textFieldTipoPelaje.getText());
                ps.setString(14, textFieldTipoComida.getText());
                ps.setString(15, textFieldRutDueno.getText());

                ps.executeUpdate();
                cargarTabla(listaMascotas);
                limpiarFormulario();

            } catch (SQLException e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Error al agregar: " + e.getMessage()).show();
            } catch (NumberFormatException e) {
                new Alert(Alert.AlertType.ERROR, "Edad y Peso deben ser números").show();
            }
        });

        btnUpdate.setOnAction(event -> {
            Mascotas seleccionado = tableMascotas.getSelectionModel().getSelectedItem();
            if (seleccionado == null) {
                new Alert(Alert.AlertType.WARNING, "Seleccione una mascota de la tabla").show();
                return;
            }

            try (Connection connection = DatabaseConnection.getConnection()) {
                String sql = "UPDATE mascotas SET nombre=?, especie=?, raza=?, edad=?, genero=?, nombredueno=?, telefonodueno=?, peso=?, estado=?, tipo=?, tamano=?, niveldeactividad=?, tipodepelaje=?, tipodecomida=?, rutdeldueno=? WHERE id=?";

                PreparedStatement ps = connection.prepareStatement(sql);
                ps.setString(1, textFieldNombre.getText());
                ps.setString(2, textFieldEspecie.getText());
                ps.setString(3, textFieldRaza.getText());
                ps.setInt(4, Integer.parseInt(textFieldEdad.getText()));
                ps.setString(5, textFieldGenero.getText());
                ps.setString(6, textFieldNombreDueno.getText());
                ps.setString(7, textFieldTelefonoDueno.getText());
                ps.setInt(8, Integer.parseInt(textFieldPeso.getText()));
                ps.setString(9, textFieldEstado.getText());
                ps.setString(10, textFieldTipo.getText());
                ps.setString(11, textFieldTamano.getText());
                ps.setString(12, textFieldNivelActividad.getText());
                ps.setString(13, textFieldTipoPelaje.getText());
                ps.setString(14, textFieldTipoComida.getText());
                ps.setString(15, textFieldRutDueno.getText());
                ps.setInt(16, seleccionado.getId());

                ps.executeUpdate();
                cargarTabla(listaMascotas);
                limpiarFormulario();

                new Alert(Alert.AlertType.INFORMATION, "Mascota actualizada correctamente").show();

            } catch (SQLException e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Error al actualizar: " + e.getMessage()).show();
            } catch (NumberFormatException e) {
                new Alert(Alert.AlertType.ERROR, "Edad y Peso deben ser números").show();
            }
        });

        btnDelete.setOnAction(event -> {
            Mascotas seleccionado = tableMascotas.getSelectionModel().getSelectedItem();
            if (seleccionado == null) {
                new Alert(Alert.AlertType.WARNING, "Seleccione una mascota de la tabla").show();
                return;
            }

            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "¿Está seguro de eliminar esta mascota?");
            if (confirm.showAndWait().get() == ButtonType.OK) {
                try (Connection connection = DatabaseConnection.getConnection()) {
                    String sql = "DELETE FROM mascotas WHERE id = ?";
                    PreparedStatement ps = connection.prepareStatement(sql);
                    ps.setInt(1, seleccionado.getId());
                    ps.executeUpdate();

                    cargarTabla(listaMascotas);
                    limpiarFormulario();
                    new Alert(Alert.AlertType.INFORMATION, "Mascota eliminada").show();

                } catch (SQLException e) {
                    e.printStackTrace();
                    new Alert(Alert.AlertType.ERROR, "Error al eliminar: " + e.getMessage()).show();
                }
            }
        });


        btnLimpiar.setOnAction(e -> limpiarFormulario());

        HBox tableFormHBox = new HBox(15, tableMascotas, formVBox);
        VBox root = new VBox(10, tableFormHBox, botonesHBox);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 1250, 650);
        Stage stage = new Stage();
        stage.setTitle("Veterinaria - " + usuario.getNombre());
        stage.setScene(scene);
        stage.show();
    }

    public void cargarTabla(ObservableList<Mascotas> listaMascotas) {
        listaMascotas.clear();
        try (Connection connection = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM mascotas";
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                listaMascotas.add(new Mascotas(
                        rs.getInt("id"),
                        0, // precio (no se usa, pero el constructor lo pide)
                        rs.getString("nombre"),
                        rs.getString("especie"),
                        rs.getString("raza"),
                        rs.getInt("edad"),
                        rs.getString("genero"),
                        rs.getString("nombredueno"),
                        rs.getString("telefonodueno"),
                        rs.getInt("peso"),
                        rs.getString("estado"),
                        rs.getString("tipo"),
                        rs.getString("tamano"),
                        rs.getString("niveldeactividad"),
                        rs.getString("tipodepelaje"),
                        rs.getString("tipodecomida"),
                        rs.getString("rutdeldueno")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al cargar tabla: " + e.getMessage());
            e.printStackTrace();
        }
    }


    public void limpiarFormulario() {
        textFieldId.clear();
        textFieldNombre.clear();
        textFieldEspecie.clear();
        textFieldRaza.clear();
        textFieldEdad.clear();
        textFieldGenero.clear();
        textFieldNombreDueno.clear();
        textFieldTelefonoDueno.clear();
        textFieldPeso.clear();
        textFieldEstado.clear();
        textFieldTipo.clear();
        textFieldTamano.clear();
        textFieldNivelActividad.clear();
        textFieldTipoPelaje.clear();
        textFieldTipoComida.clear();
        textFieldRutDueno.clear();
    }

    public static void main(String[] args) {
        launch();
    }
}