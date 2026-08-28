module com.example.registrocallificacionesfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.registrocallificacionesfx to javafx.fxml;
    exports com.example.registrocallificacionesfx;
}