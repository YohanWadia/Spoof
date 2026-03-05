package org.example.buttonclicker;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;

import java.util.Random;

public class HelloController {

    @FXML
    Button btn;

    @FXML
    protected void forActionEvent() {

        System.out.println("OnAction Fired,,,,,YEAH!");
    }

    public void forMouseClick(MouseEvent mouseEvent) {

        System.out.println("MouaeClicked  xxxxxxxxxx");
    }

    public void forMouseEntered(MouseEvent mouseEvent) {

        System.out.println("Mouse Over .......");
    }


}
