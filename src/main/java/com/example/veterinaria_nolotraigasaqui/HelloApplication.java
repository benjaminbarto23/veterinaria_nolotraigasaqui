package com.example.veterinaria_nolotraigasaqui;
import com.example.veterinaria_nolotraigasaqui.model.Mascotas;
import com.example.veterinaria_nolotraigasaqui.views.CrearPaciente;
import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class HelloApplication extends Application  {
    @Override
    public void start(Stage stage) throws IOException{
        ArrayList<Mascotas> paciente = new ArrayList<>();

        CrearPaciente crearPaciente  = new CrearPaciente();
        crearPaciente.pantallaFormualario(paciente,stage);



    }


}