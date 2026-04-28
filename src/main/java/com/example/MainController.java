/*
* File: MainController.java
* Author: Magyar Márk
* Copyright: 2026, Magyar Márk
* Group: Szoft I/N
* Date: 2026-04-28
* Github: https://github.com/DexTher22/atlos_dolgozat
* Licenc: MIT
*/

package com.example;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;


import javafx.scene.control.TextField;

public class MainController {

    @FXML
    private TextField resultField;

    @FXML
    private TextField sideAField;

    @FXML
    private TextField sideBField;

    @FXML
    void onClickCalcButton(ActionEvent event) {
        startCalc();
    }

    @FXML
    void onClickExitButton(ActionEvent event) {
        Platform.exit();
    }

    void startCalc() {
        double sideA = Double.parseDouble(sideAField.getText());
        Storage.writeFile(String.valueOf(sideA));
        Storage.writeFile(" ; ");
        double sideB = Double.parseDouble(sideBField.getText());
        Storage.writeFile(String.valueOf(sideB));
        Storage.writeFile("\n");
        resultField.setText(String.valueOf(Rectangle.calcDiagonal(sideA, sideB)));
    }

}
