package com.example.veterinaria_nolotraigasaqui.views;

import com.example.veterinaria_nolotraigasaqui.model.Mascotas;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;

public class CrearPaciente {
    public void pantallaFormualario(ArrayList<Mascotas> pacientes, Stage stage){ //pantalla inicio
       VBox boxPrincipal = new VBox();
       Scene scene = new Scene(boxPrincipal, 400, 300);
       stage.setTitle("Crear Paciente");
       stage.setScene(scene);
       stage.show();



    }
}
