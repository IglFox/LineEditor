package com.example.lineedit.controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import com.example.lineedit.service.TextOperationsService;

public class MainController {

    @FXML
    private TextField upperTextField;

    @FXML
    private TextField lowerTextField;

    private TextOperationsService operationsService;

    @FXML
    public void initialize() {
        operationsService = new TextOperationsService();
    }

    // Обработчики для меню и кнопок
    @FXML
    private void handleClearLower() {
        operationsService.clear(lowerTextField);
    }

    @FXML
    private void handleClearUpper() {
        operationsService.clear(upperTextField);
    }

    @FXML
    private void handleClearAll() {
        operationsService.clearAll(upperTextField, lowerTextField);
    }

    @FXML
    private void handleCopy() {
        operationsService.copy(upperTextField, lowerTextField);
    }

    @FXML
    private void handleConcat() {
        operationsService.concat(upperTextField, lowerTextField);
    }

    @FXML
    private void handleMove() {
        operationsService.move(upperTextField, lowerTextField);
    }

    // Геттеры для тестирования
    public TextField getUpperTextField() {
        return upperTextField;
    }

    public TextField getLowerTextField() {
        return lowerTextField;
    }
}