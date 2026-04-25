module com.example.pbl02rankingjogadores {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.pbl02rankingjogadores to javafx.fxml;
    exports com.example.pbl02rankingjogadores;
}