package com.example.registrocallificacionesfx;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class RegistroCalificacionesController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
