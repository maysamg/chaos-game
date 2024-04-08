package no.ntnu.idatg2003.gruppe21.model.game_logic;

import no.ntnu.idatg2003.gruppe21.model.math_classes.Vector2D;
import no.ntnu.idatg2003.gruppe21.model.transform.Transform2D;

import java.util.List;

public class ChaosGameDescription {
    private Vector2D minCoords;
    private Vector2D maxCoords;
    private List<Transform2D> transforms;

    public ChaosGameDescription(List<Transform2D> transforms, Vector2D minCoords, Vector2D maxCoords) {
        this.transforms = transforms;
        this.minCoords = minCoords;
        this.maxCoords = maxCoords;
    }

    public List<Transform2D> getTransforms() {
        return transforms;
    }

    public Vector2D getMinCoords() {
        return minCoords;
    }

    public Vector2D getMaxCoords() {
        return maxCoords;
    }
}
