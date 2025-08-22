package org.raymedis.customtextfield.utils;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public class CustomTextField extends StackPane {
    private final Label label = new Label();
    private final TextField textField = new TextField();
    private final DoubleProperty fontSize = new SimpleDoubleProperty(14);
    private final StringProperty floatingText = new SimpleStringProperty("");

    private boolean isUp = false; // track floating state

    public CustomTextField() {
        getChildren().addAll(textField, label);

        // Bind sizes
        textField.prefWidthProperty().bind(this.widthProperty());
        textField.prefHeightProperty().bind(this.heightProperty());
        label.prefWidthProperty().bind(this.widthProperty());

        //Adding Style
        label.getStyleClass().add("floating-label");
        textField.getStyleClass().add("text-field");

        label.textProperty().bind(floatingText);
        label.setTranslateX(5);

        // Apply font style when changed
        fontSize.addListener((obs, oldVal, newVal) -> {
            String style = "-fx-font-size: " + newVal.doubleValue() + "px;";
            textField.setStyle(style);
        });

        // Floating label behavior
        textField.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal || !textField.getText().isEmpty()) {
                moveUp();
            } else {
                moveDown();
            }
        });

        textField.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.isEmpty()) {
                moveUp();
            } else if (!textField.isFocused()) {
                moveDown();
            }
        });

        // Start label inside
        resetLabel();
    }

    private void moveUp() {
        if (isUp) return;
        isUp = true;

        label.toFront();
        label.getStyleClass().add("floating-label-up");

        // background white with rounded corners
        label.setBackground(new Background(
                new BackgroundFill(
                        Color.WHITE,
                        new CornerRadii(3),
                        Insets.EMPTY
                )
        ));

        label.prefWidthProperty().unbind();

        Bounds bounds = textField.getBoundsInLocal();
        Bounds screenBounds = textField.localToParent(bounds);

        // label ko bilkul textField ke top par set karo
        double targetY = screenBounds.getMinY() - (label.getHeight() / 2);

        // ab text ke hisaab se size le
        label.setMinWidth(Region.USE_PREF_SIZE);
        label.setPrefWidth(Region.USE_COMPUTED_SIZE);
        label.setMaxWidth(Region.USE_PREF_SIZE);

        StackPane.setAlignment(label, Pos.TOP_LEFT);
        label.setTranslateX(5);


        // animation
        Timeline t = new Timeline(
                new KeyFrame(Duration.millis(100),
                        new KeyValue(label.translateYProperty(), targetY),
                        new KeyValue(label.scaleXProperty(), 0.8),
                        new KeyValue(label.scaleYProperty(), 0.8)
                )
        );

        t.play();
    }


    private void moveDown() {
        if (!isUp) return;
        isUp = false;

        label.toBack();

        label.getStyleClass().add("floating-label");

        StackPane.setAlignment(label,Pos.CENTER_LEFT);

        Timeline t = new Timeline(
                new KeyFrame(Duration.millis(100),
                        new KeyValue(label.translateYProperty(), 0),
                        new KeyValue(label.scaleXProperty(), 1),
                        new KeyValue(label.scaleYProperty(), 1)

                )
        );
        t.setOnFinished(e -> label.setBackground(null));
        t.play();
    }

    private void resetLabel() {
        label.setTranslateX(2);
        label.setTranslateY(0);
    }

    //getter for what we type in the textfield box
    public TextField getTextField() {
        return textField;
    }



    // 2. Getter
    public String getFloatingText() {
        return floatingText.get();
    }

    // 3. Setter
    public void setFloatingText(String text) {
        floatingText.set(text);
    }

    // 4. Property accessor
    public StringProperty floatingTextProperty() {
        return floatingText;
    }

    // --- Font Size ---
    public double getFontSize() {
        return fontSize.get();
    }
    public void setFontSize(double value) {
        fontSize.set(value);
        label.setStyle("-fx-font-size: " + value + "px;");
    }
    public DoubleProperty fontSizeProperty() {
        return fontSize;
    }
}
