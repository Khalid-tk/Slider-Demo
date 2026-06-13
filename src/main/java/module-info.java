module org.example.sliderdemo {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.sliderdemo to javafx.fxml;
    exports org.example.sliderdemo;
}