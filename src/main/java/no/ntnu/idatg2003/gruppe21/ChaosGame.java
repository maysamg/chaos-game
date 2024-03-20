package no.ntnu.idatg2003.gruppe21;

import no.ntnu.idatg2003.gruppe21.ChaosCanvas;
import no.ntnu.idatg2003.gruppe21.ChaosGameDescription;
import no.ntnu.idatg2003.gruppe21.math_classes.Vector2D;
import no.ntnu.idatg2003.gruppe21.transform.Transform2D;

import java.util.Random;

public class ChaosGame {
    private ChaosCanvas canvas;
    private ChaosGameDescription description;
    private Vector2D currentPoint;
    private Random random;

    public ChaosGame(ChaosGameDescription description, int width, int height) {
        this.canvas = new ChaosCanvas(width, height, description.getMinCoords(), description.getMaxCoords());
        this.description = description;
        this.currentPoint = new Vector2D(0, 0); // Initialize to (0,0)
        this.random = new Random();
    }
    public ChaosGameDescription getDescription() {
        return this.description;
    }

    public void runSteps(int steps) {
        for (int i = 0; i < steps; i++) {
            // Select a random transformation
            int transformIndex = random.nextInt(description.getTransforms().size());
            Transform2D transform = description.getTransforms().get(transformIndex);

            // Apply the transformation to the current point
            currentPoint = transform.transform(currentPoint);

            // Draw the transformed point on the canvas
            canvas.putPixel(currentPoint);
        }
    }

    public ChaosCanvas getCanvas() {
        return canvas;
    }

    public boolean[][] getGrid() {
        return canvas.getGrid();
    }
}