package com.example.GUITask;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class CalculatorApp extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Simple Calculator");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        Label num1Label = new Label("Number 1:");
        TextField num1Field = new TextField();
        num1Field.setPromptText("Enter first number");

        Label num2Label = new Label("Number 2:");
        TextField num2Field = new TextField();
        num2Field.setPromptText("Enter second number");

        Button addButton = new Button("+");
        Button subtractButton = new Button("-");

        Label resultLabel = new Label("Result:");
        Label resultValue = new Label("0");
        resultValue.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        grid.add(num1Label, 0, 0);
        grid.add(num1Field, 1, 0);
        grid.add(num2Label, 0, 1);
        grid.add(num2Field, 1, 1);
        grid.add(addButton, 0, 2);
        grid.add(subtractButton, 1, 2);
        grid.add(resultLabel, 0, 3);
        grid.add(resultValue, 1, 3);

        addButton.setOnAction(e -> handleCalculation(num1Field, num2Field, resultValue, "add"));
        subtractButton.setOnAction(e -> handleCalculation(num1Field, num2Field, resultValue, "subtract"));

        Scene scene = new Scene(grid, 350, 250);
        primaryStage.setScene(scene);
        primaryStage.show();
    }


    private void handleCalculation(TextField num1Field, TextField num2Field, Label resultValue, String operation) {
        try {
            double num1 = Double.parseDouble(num1Field.getText());
            double num2 = Double.parseDouble(num2Field.getText());
            double result = 0;

            if (operation.equals("add")) {
                result = num1 + num2;
            } else if (operation.equals("subtract")) {
                result = num1 - num2;
            }

            resultValue.setText(String.valueOf(result));

        } catch (NumberFormatException ex) {
            resultValue.setText("Error: Invalid input!");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
