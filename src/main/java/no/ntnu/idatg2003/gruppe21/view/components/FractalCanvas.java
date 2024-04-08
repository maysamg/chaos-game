package no.ntnu.idatg2003.gruppe21.view.components;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;
import javafx.scene.paint.Color;
import no.ntnu.idatg2003.gruppe21.model.game_logic.ChaosCanvas;
import no.ntnu.idatg2003.gruppe21.model.game_logic.ChaosGame;
import no.ntnu.idatg2003.gruppe21.model.math_classes.Vector2D;

public class FractalCanvas extends Canvas {
    private ChaosCanvas chaosCanvas;
    private ImageView imageView;
    private boolean drawOnCanvas;
    private ChaosGame chaosGame;

    public FractalCanvas() {
        this.drawOnCanvas = false; // Sett standardverdien til false
        this.chaosCanvas = new ChaosCanvas(600, 400, new Vector2D(0, 0), new Vector2D(1, 1));
        this.imageView = new ImageView();
        this.setWidth(600);
        this.setHeight(400);
        this.widthProperty().addListener(evt -> drawFractal());
        this.heightProperty().addListener(evt -> drawFractal());

        // Setter ID for FractalCanvas
        this.setId("fractal-canvas");
    }

    public void setDrawOnCanvas(boolean drawOnCanvas) {
        this.drawOnCanvas = drawOnCanvas;
    }
    public void updateChaosGame(ChaosGame newChaosGame) {
        this.chaosGame = newChaosGame;
        drawFractal(); // Tegner fraktalen på nytt med den oppdaterte ChaosGame instansen
    }

    private void drawFractal() {
        if (drawOnCanvas) {
            GraphicsContext gc = getGraphicsContext2D();
            gc.setFill(Color.WHITE);
            gc.fillRect(0, 0, getWidth(), getHeight());

            int maxValue = chaosCanvas.getMaxValue();
            for (int i = 0; i < chaosCanvas.getWidth(); i++) {
                for (int j = 0; j < chaosCanvas.getHeight(); j++) {
                    int value = chaosCanvas.getValueAt(i, j);
                    if (value > 0) {
                        double intensity = (double) value / maxValue;
                        gc.setFill(Color.color(0, 0, 0, intensity));
                        gc.fillRect(i, j, 1, 1);
                    }
                }
            }
        } else {
            WritableImage writableImage = new WritableImage((int) getWidth(), (int) getHeight());
            PixelWriter pixelWriter = writableImage.getPixelWriter();

            int maxValue = chaosCanvas.getMaxValue();
            for (int i = 0; i < chaosCanvas.getWidth(); i++) {
                for (int j = 0; j < chaosCanvas.getHeight(); j++) {
                    int value = chaosCanvas.getValueAt(i, j);
                    if (value > 0) {
                        double intensity = (double) value / maxValue;
                        pixelWriter.setColor(i, j, Color.color(0, 0, 0, intensity));
                    } else {
                        pixelWriter.setColor(i, j, Color.WHITE);
                    }
                }
            }
            imageView.setImage(writableImage);
        }
    }



    public ImageView getImageView() {
        return imageView;
    }
}