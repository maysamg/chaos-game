package no.ntnu.idatg2003.gruppe21.view.components;

import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.Pane;

public class FractalDisplay extends Pane {
    private ImageView imageView;
    private FractalCanvas fractalCanvas;

    public FractalDisplay(FractalCanvas fractalCanvas) {
        this.fractalCanvas = fractalCanvas;
        // Oppretter en ny ImageView for å vise fraktalbildet
        imageView = new ImageView();

        // Legger til ImageView i denne Pane
        this.getChildren().add(imageView); // Legg til imageView her

        // Setter CSS ID for styling
        this.setId("fractal-display");
    }

    public void displayFractal(WritableImage fractalImage) {
        // Setter bildet til ImageView for å vise fraktalbildet
        imageView.setImage(fractalImage);
    }
}