module com.example.estetica_canina_colita_feliz {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.estetica_canina_colita_feliz to javafx.fxml;
    exports com.example.estetica_canina_colita_feliz;
}