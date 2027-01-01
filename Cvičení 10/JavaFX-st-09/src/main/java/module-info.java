module com.example.javafxst09 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.javafxst09 to javafx.fxml;
    exports com.example.javafxst09;
}