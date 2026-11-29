package ru.oivt.rectanglecli.ui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ru.oivt.rectanglecli.model.Rectangle;

import java.util.Locale;

public class MainController {

    @FXML private TextField fieldA;
    @FXML private TextField fieldB;
    @FXML private Label resultLabel;

    
    private Rectangle getRectangleFromFields() {
        try {
            double a = Double.parseDouble(fieldA.getText().trim());
            double b = Double.parseDouble(fieldB.getText().trim());
            
            if (a <= 0 || b <= 0) {
                resultLabel.setText("Ошибка: значения должны быть > 0");
                return null;
            }
            return new Rectangle(a, b);
        } catch (NumberFormatException e) {
            resultLabel.setText("Ошибка: введите числа (например 10 или 3.5)");
            return null;
        }
    }

    @FXML
    private void onPerimeter() {
        Rectangle rect = getRectangleFromFields();
        if (rect != null) {
            double p = rect.perimeter();
            resultLabel.setText(String.format(Locale.US, "Периметр P = %.2f", p));
        }
    }

    @FXML
    private void onArea() {
        Rectangle rect = getRectangleFromFields();
        if (rect != null) {
            double s = rect.area();
            resultLabel.setText(String.format(Locale.US, "Площадь S = %.2f", s));
        }
    }

    @FXML
    private void onDiagonal() {
        Rectangle rect = getRectangleFromFields();
        if (rect != null) {
            double d = rect.diagonal();
            resultLabel.setText(String.format(Locale.US, "Диагональ d = %.2f", d));
        }
    }
}