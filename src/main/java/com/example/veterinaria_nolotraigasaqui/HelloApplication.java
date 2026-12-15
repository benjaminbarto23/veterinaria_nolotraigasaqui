
package com.example.veterinaria_nolotraigasaqui;

import com.example.veterinaria_nolotraigasaqui.views.CrearPaciente;
import com.example.veterinaria_nolotraigasaqui.views.IngresarDuenio;
import com.example.veterinaria_nolotraigasaqui.views.VerPaciente;
import com.example.veterinaria_nolotraigasaqui.views.CrearConsulta;
import com.example.veterinaria_nolotraigasaqui.views.VerConsulta;
import com.example.veterinaria_nolotraigasaqui.views.VerDuenio;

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

        Label titulo = new Label("Veterinaria No Lo Traigas Aquí");

        Button btnDuenos = new Button("Ingresar Dueño");
        Button btnVerDuenos = new Button("Ver Dueños");
        Button btnCrearPaciente = new Button("Crear Paciente");
        Button btnVerPacientes = new Button("Ver Pacientes");
        Button btnConsultas = new Button("Registrar Consulta");
        Button btnVerConsultas = new Button("Ver Consultas");
        Button btnSalir = new Button("Salir");

        // Ingresar dueño
        btnDuenos.setOnAction(event -> {
            IngresarDuenio pantalla = new IngresarDuenio();
            pantalla.pantallaDuenio(stage);
        });

        // Ver dueños
        btnVerDuenos.setOnAction(event -> {
            VerDuenio pantalla = new VerDuenio();
            pantalla.pantallaDuenios(stage);
        });

        // Crear paciente
        btnCrearPaciente.setOnAction(event -> {
            CrearPaciente pantalla = new CrearPaciente();
            pantalla.pantallaFormualario(stage);
        });

        // Ver pacientes
        btnVerPacientes.setOnAction(event -> {
            VerPaciente pantalla = new VerPaciente();
            pantalla.pantallaFormualario(stage);
        });

        // Registrar consulta
        btnConsultas.setOnAction(event -> {
            CrearConsulta pantalla = new CrearConsulta();
            pantalla.pantallaConsulta(stage);
        });

        // Ver consultas
        btnVerConsultas.setOnAction(event -> {
            VerConsulta pantalla = new VerConsulta();
            pantalla.pantallaVerConsulta(stage);
        });

        // Salir
        btnSalir.setOnAction(event -> stage.close());

        VBox boxPrincipal = new VBox(
                15,
                titulo,
                btnDuenos,
                btnVerDuenos,
                btnCrearPaciente,
                btnVerPacientes,
                btnConsultas,
                btnVerConsultas,
                btnSalir
        );

        boxPrincipal.setAlignment(Pos.CENTER);
        boxPrincipal.setPadding(new Insets(30));

        Scene scene = new Scene(boxPrincipal, 450, 500);

        stage.setTitle("Veterinaria No Lo Traigas Aquí");
        stage.setScene(scene);
        stage.show();
    }

    public static void mostrarMenu(Stage stage) {
        HelloApplication aplicacion = new HelloApplication();
        aplicacion.start(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}


