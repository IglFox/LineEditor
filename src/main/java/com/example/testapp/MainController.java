package com.example.testapp;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.controlsfx.control.textfield.TextFields;

import java.io.*;
import java.nio.file.Files;
import java.util.ArrayList;

public class MainController {

    @FXML private MenuItem NewFileMenuItem;
    @FXML private MenuItem SaveMenuItem;
    @FXML private MenuItem OpenMenuItem;
    @FXML private MenuItem ClearMenuItem;
    @FXML private MenuItem AboutMenuItem;
    @FXML private TextField TopTextField;
    @FXML private Button TopClearButton;
    @FXML private TextField BottomTextField;
    @FXML private Button BottomClearButton;
    @FXML private Button TopCopyButton;
    @FXML private Button TopConcatButton;
    @FXML private Button BottomCopyButton;
    @FXML private Button TopMoveButton;
    @FXML private Button BottomConcatButton;
    @FXML private Button BottomMoveButton;

    private File currentFile;
    private Stage primaryStage;

    @FXML
    public void initialize() {
        System.out.println("Line Editor started!");
        setupActions();
    }

    public void setPrimaryStage(Stage stage) {
        this.primaryStage = stage;
        updateWindowTitle();
    }

    private void updateWindowTitle() {
        if (primaryStage != null) {
            if (currentFile != null) {
                primaryStage.setTitle(currentFile.getName() + " - Line Editor");
            } else {
                primaryStage.setTitle("Untitled - Line Editor");
            }
        }
    }

    @FXML
    private void setupActions() {
        TopCopyButton.setOnAction(e -> handleTextOperation("TOP_COPY"));
        TopConcatButton.setOnAction(e -> handleTextOperation("TOP_CONCAT"));
        TopMoveButton.setOnAction(e -> handleTextOperation("TOP_MOVE"));

        // Нижние кнопки
        BottomCopyButton.setOnAction(e -> handleTextOperation("BOTTOM_COPY"));
        BottomConcatButton.setOnAction(e -> handleTextOperation("BOTTOM_CONCAT"));
        BottomMoveButton.setOnAction(e -> handleTextOperation("BOTTOM_MOVE"));

        // Кнопки очистки
        TopClearButton.setOnAction(e -> handleClear("TOP"));
        BottomClearButton.setOnAction(e -> handleClear("BOTTOM"));

        // Верхняя панель
        SaveMenuItem.setOnAction(e -> handleMenuOperation("SAVE"));
        OpenMenuItem.setOnAction(e -> handleMenuOperation("OPEN"));
        ClearMenuItem.setOnAction(e -> handleMenuOperation("CLEAR_ALL"));
        AboutMenuItem.setOnAction(e -> handleMenuOperation("ABOUT"));
        NewFileMenuItem.setOnAction(e -> handleMenuOperation("NEW_FILE"));
    }

    @FXML
    private void handleTextOperation(String operation) {
        String TopText = TopTextField.getText();
        String BottomText = BottomTextField.getText();

        switch (operation) {
            case "TOP_COPY":
                BottomTextField.setText(TopText);
                break;

            case "TOP_CONCAT":
                TopTextField.setText(TopText + BottomText);
                break;

            case "TOP_MOVE":
                BottomTextField.setText(TopText);
                TopTextField.clear();
                break;

            case "BOTTOM_COPY":
                TopTextField.setText(BottomText);
                break;

            case "BOTTOM_CONCAT":
                BottomTextField.setText(BottomText + TopText);
                break;

            case "BOTTOM_MOVE":
                TopTextField.setText(BottomText);
                BottomTextField.clear();
                break;
        }
    }

    @FXML
    private void handleMenuOperation(String operation) {
        switch (operation) {
            case "SAVE" -> handleSave();
            case "OPEN" -> handleOpen();
            case "CLEAR_ALL" -> handleClearAll();
            case "ABOUT" -> handleAbout();
            case "NEW_FILE" -> handleNewFile();
        }
    }

    private void handleNewFile() {
        currentFile = null;
        TopTextField.clear();
        BottomTextField.clear();
        updateWindowTitle();
        showInfo("New file created");
        }


    private void handleSave() {
        String Texts = TopTextField.getText() + BottomTextField.getText();
        if (Texts.isEmpty()) {
            showWarning("Nothing to save - output is empty!");
            return;
        }

        String contentToSave = BottomTextField.getText() + " " + TopTextField.getText();

        if (currentFile == null) {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Save Text File");
            fileChooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("Text Files", "*.txt")
            );
            currentFile = fileChooser.showSaveDialog(null);
        }

        if (currentFile != null) {
            try {
                Files.writeString(currentFile.toPath(), contentToSave);
                showInfo("File saved: " + currentFile.getName());
                updateWindowTitle();
            } catch (IOException e) {
                showError("Error saving file: " + e.getMessage());
            }
        }
    }

    private void handleOpen() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Text File");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Text Files", "*.txt")
        );

        File file = fileChooser.showOpenDialog(null);
        if (file != null) {
            try {
                String content = Files.readString(file.toPath());
                String[] strings = content.split("\\s+", 2); // Разделить на 2 части максимум

                if (strings.length >= 1) {
                    TopTextField.setText(strings[0]);
                }
                if (strings.length >= 2) {
                    BottomTextField.setText(strings[1]);
                }
                currentFile = file;
                showInfo("File loaded: " + file.getName());
            } catch (IOException e) {
                showError("Error reading file: " + e.getMessage());
            }
        }
    }

    private void handleClearAll() {
        TopTextField.clear();
        BottomTextField.clear();
        showInfo("All fields cleared");
    }

    private void handleAbout() {
        try {
            // Читаем файл из resources
            InputStream inputStream = getClass().getResourceAsStream("about.txt");
            if (inputStream != null) {
                String aboutText = new String(inputStream.readAllBytes(), "UTF-8");
                inputStream.close();

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("About");
                alert.setHeaderText("Line Editor - Laboratory Work №6");
                alert.setContentText(aboutText);
                alert.getDialogPane().setPrefSize(500, 400); // Увеличиваем размер окна
                alert.showAndWait();
            } else {
                showError("About file not found!");
            }
        } catch (IOException e) {
            showError("Error reading about file: " + e.getMessage());
        }
    }


    @FXML
    private void handleClear(String target) {
        switch (target) {
            case "TOP" -> TopTextField.clear();
            case "BOTTOM" -> BottomTextField.clear();
        }
    }

    private void showInfo(String message) {
        showAlert(Alert.AlertType.INFORMATION, "Info", message);
    }

    private void showWarning(String message) {
        showAlert(Alert.AlertType.WARNING, "Warning", message);
    }

    private void showError(String message) {
        showAlert(Alert.AlertType.ERROR, "Error", message);
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
