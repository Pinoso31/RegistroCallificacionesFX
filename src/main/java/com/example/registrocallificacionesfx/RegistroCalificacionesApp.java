package com.example.registrocallificacionesfx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class
RegistroCalificacionesApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(RegistroCalificacionesApp.class.getResource("Registro-Calificaciones.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 480, 600);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
