/*
* File: MainController.java
* Author: Erős István
* Copyright: 2026, Erős István
* Group: Szoft m15
* Date: 2026-12-03
* Github: https://github.com/erosistvan/
* Licenc: MIT
*/

package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private TextField alphaField;

    @FXML
    private TextField radiusField;

    @FXML
    private TextField sideField;

    @FXML
    void onClickCalcButton(ActionEvent event) {
        startCalculation();
    }

    void startCalculation() {
        String sideStr = sideField.getText();
        String alphaStr = alphaField.getText();
        double side = Double.parseDouble(sideStr);
        double alpha = Double.parseDouble(alphaStr);

        double rad = alpha * Math.PI / 180;
        double radius = 1.0/2.0 * side * Math.sin(rad);
        radiusField.setText(Double.toString(radius));
    }

}
