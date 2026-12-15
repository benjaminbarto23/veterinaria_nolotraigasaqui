package com.example.veterinaria_nolotraigasaqui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {
        MenuPrincipal menu = new MenuPrincipal();
        menu.pantallaMenu(stage);
    }

    public class MenuPrincipal {

        public void pantallaMenu(Stage stage) {

            Label titulo = new Label("Veterinaria No Lo Traigas Aquí");
            titulo.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

            Button btnMascotas = new Button("Gestionar Mascotas");
            Button btnDuenios = new Button("Gestionar Dueños");
            Button btnConsultas = new Button("Registrar Consulta");
            Button btnSalir = new Button("Salir");


            btnMascotas.setPrefWidth(220);
            btnDuenios.setPrefWidth(220);
            btnConsultas.setPrefWidth(220);
            btnSalir.setPrefWidth(220);

            btnMascotas.setOnAction(event -> {
                System.out.println("Abrir gestión de Mascotas");
            });

            btnDuenios.setOnAction(event -> {
                System.out.println("Abrir gestión de Dueños");

            });

            btnConsultas.setOnAction(event -> {
                System.out.println("Abrir el registro de Consultas");
            });

            btnSalir.setOnAction(event -> {
                stage.close();
            });

            VBox boxPrincipal = new VBox(15,
                    titulo,
                    btnMascotas,
                    btnDuenios,
                    btnConsultas,
                    btnSalir
            );
            boxPrincipal.setAlignment(Pos.CENTER);
            boxPrincipal.setPadding(new Insets(30));

            Scene scene = new Scene(boxPrincipal, 420, 380);

            stage.setTitle("Veterinaria No Lo Traigas Aquí - Menú Principal");
            stage.setScene(scene);
            stage.show();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}