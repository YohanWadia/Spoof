module org.example.buttonclicker {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.buttonclicker to javafx.fxml;
    exports org.example.buttonclicker;
}