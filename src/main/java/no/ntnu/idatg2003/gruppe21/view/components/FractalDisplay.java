package no.ntnu.idatg2003.gruppe21.view.components;

import javafx.scene.image.ImageView;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.Pane;

import java.util.logging.Logger;

public class FractalDisplay extends Pane {
    private ImageView imageView;
    private FractalCanvas fractalCanvas;

    // Opprett en Logger-instans
    private static final Logger logger = Logger.getLogger(FractalDisplay.class.getName());

    public FractalDisplay(FractalCanvas fractalCanvas) {
        this.fractalCanvas = fractalCanvas;
        // Oppretter en ny ImageView for å vise fraktalbildet
        imageView = new ImageView();

        // Legger til ImageView i denne Pane
        this.getChildren().add(imageView); // Legg til imageView her

        // Setter CSS ID for styling
        this.setId("fractal-display");

        // Logg at ImageView er lagt til i Pane
        logger.info("ImageView added to Pane");
    }

    public void displayFractal(WritableImage fractalImage) {
        // Setter bildet til ImageView for å vise fraktalbildet
        imageView.setImage(fractalImage);

        // Logg at bildet er satt til ImageView
        logger.info("Image set to ImageView");
    }
}