package no.ntnu.idatg2003.gruppe21.model.game_logic;

import no.ntnu.idatg2003.gruppe21.model.math_classes.Vector2D;
import no.ntnu.idatg2003.gruppe21.model.transform.Transform2D;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ChaosGame {
    private ChaosCanvas canvas;
    private ChaosGameDescription description;
    private Vector2D currentPoint;
    private Random random;
    private List<ChaosGameObserver> observers; // List to hold the observers

    public ChaosGame(ChaosGameDescription description, int width, int height) {
        this.canvas = new ChaosCanvas(width, height, description.getMinCoords(), description.getMaxCoords());
        this.description = description;
        this.currentPoint = new Vector2D(0, 0); // Initialize to (0,0)
        this.random = new Random();
        this.observers = new ArrayList<>(); // Initialize the list of observers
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
        notifyObservers(); // Notify observers after running steps
    }

    public ChaosCanvas getCanvas() {
        return canvas;
    }

    public boolean[][] getGrid() {
        return canvas.getGrid();
    }

    // Method to register an observer
    public void registerObserver(ChaosGameObserver observer) {
        observers.add(observer);
    }

    // Method to notify all registered observers
    private void notifyObservers() {
        for (ChaosGameObserver observer : observers) {
            observer.update();
        }
    }
}