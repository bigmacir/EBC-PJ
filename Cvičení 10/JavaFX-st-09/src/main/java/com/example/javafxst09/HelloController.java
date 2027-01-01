package com.example.javafxst09;

import javafx.beans.binding.Bindings;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.util.converter.NumberStringConverter;

import java.net.URL;
import java.util.ResourceBundle;

public class HelloController implements Initializable {
    @FXML
    private Label welcomeText;

    @FXML
    private Button button1;

    @FXML
    private Slider slider;

    @FXML
    private TextField textfield;

    IntegerProperty value = new SimpleIntegerProperty(500);

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    protected void onButtonMouseEntered(MouseEvent event) {
        if (event.getSource() instanceof Button b) {
            b.setText("Mouse On");
        }
    }

    @FXML
    protected void onButtonMouseExited(MouseEvent event) {
        if (event.getSource() instanceof Button b) {
            b.setText("Mouse Off");
        }
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        slider.valueProperty().bindBidirectional(value);
        textfield.textProperty().bindBidirectional(value,
                new NumberStringConverter());

        /*
        Bindings.bindBidirectional(textfield.textProperty(),
                slider.valueProperty(),
                new NumberStringConverter());

         */
    }
}
