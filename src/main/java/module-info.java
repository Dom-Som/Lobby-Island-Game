module org.example.psp {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.psp to javafx.fxml;
    exports org.example.psp;
}