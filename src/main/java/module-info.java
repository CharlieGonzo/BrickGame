module org.example.brickbreak {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.brickbreak to javafx.fxml;
    exports org.example.brickbreak;
}