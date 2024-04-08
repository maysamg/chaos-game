package no.ntnu.idatg2003.gruppe21.view.components;

import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.VBox;

public class ToolPanel extends VBox {
    private Slider a00Slider, a01Slider, a10Slider, a11Slider, x0Slider, x1Slider;

    public ToolPanel() {
        // Opprett og legg til Slider-objekter med verdibokser for hver verdi i AffineTransform2D
        createSliderWithLabel("a00");
        createSliderWithLabel("a01");
        createSliderWithLabel("a10");
        createSliderWithLabel("a11");
        createSliderWithLabel("x0");
        createSliderWithLabel("x1");
    }

    private void createSliderWithLabel(String id) {
        Label label = new Label(id);
        label.setId(id + "-label"); // Setter CSS ID for label

        Slider slider = new Slider();
        slider.setId(id + "-slider"); // Setter CSS ID for slider

        Label valueLabel = new Label();
        valueLabel.setId(id + "-value-label"); // Setter CSS ID for verdiboks

        // Binder verdiboksen til sliderens verdi
        slider.valueProperty().addListener((observable, oldValue, newValue) -> {
            valueLabel.setText(String.format("%.2f", newValue.doubleValue()));
        });

        VBox sliderBox = new VBox(label, slider, valueLabel);
        sliderBox.setId(id + "-slider-box"); // Setter CSS ID for hele slider-boksen

        this.getChildren().add(sliderBox);
    }

    // Legg til getter-metoder for de nye Slider-objektene
    public Slider getA00Slider() {
        return a00Slider;
    }

    public Slider getA01Slider() {
        return a01Slider;
    }

    public Slider getA10Slider() {
        return a10Slider;
    }

    public Slider getA11Slider() {
        return a11Slider;
    }

    public Slider getX0Slider() {
        return x0Slider;
    }

    public Slider getX1Slider() {
        return x1Slider;
    }
}