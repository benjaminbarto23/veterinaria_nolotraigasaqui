package com.example.veterinaria_nolotraigasaqui;
import com.example.veterinaria_nolotraigasaqui.DatabaseConnection.DatabaseConnection;
import com.example.veterinaria_nolotraigasaqui.model.Mascotas;
import com.example.veterinaria_nolotraigasaqui.model.Usuario;
import com.example.veterinaria_nolotraigasaqui.views.CrearPaciente;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.AccessibleRole;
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
import java.util.ArrayList;

public class HelloApplication extends Application  {
    @Override
    public void start(Stage stage) throws IOException{
        ArrayList<Mascotas> paciente = new ArrayList<>();

        CrearPaciente crearPaciente  = new CrearPaciente();
        crearPaciente.pantallaFormualario(paciente,stage);



    }


}