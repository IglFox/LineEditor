package com.example.lineedit.service;

import javafx.scene.control.TextField;

public class TextOperationsService {

    public void clear(TextField field) {
        if (field != null) {
            field.clear();
        }
    }

    public void clearAll(TextField... fields) {
        for (TextField field : fields) {
            if (field != null) {
                field.clear();
            }
        }
    }

    public void copy(TextField source, TextField destination) {
        if (source != null && destination != null) {
            destination.setText(source.getText());
        }
    }

    public void concat(TextField source, TextField destination) {
        if (source != null && destination != null) {
            String currentText = destination.getText();
            String sourceText = source.getText();
            destination.setText(currentText + sourceText);
        }
    }

    public void move(TextField source, TextField destination) {
        if (source != null && destination != null) {
            destination.setText(source.getText());
            source.clear();
        }
    }

    // Дополнительные операции из задания
    public String reverse(String text) {
        return new StringBuilder(text).reverse().toString();
    }

    public void reverse(TextField field) {
        if (field != null) {
            field.setText(reverse(field.getText()));
        }
    }
}