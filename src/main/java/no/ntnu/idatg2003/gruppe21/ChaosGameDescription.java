package no.ntnu.idatg2003.gruppe21;

import no.ntnu.idatg2003.gruppe21.math_classes.Vector2D;
import no.ntnu.idatg2003.gruppe21.transform.AffineTransform2D;
import no.ntnu.idatg2003.gruppe21.transform.Transform2D;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <h2>ChaosGameDescription - a type of controller class</h2>
 * <p>This class is used to describe the chaos game</p>
 * <p><b>Usage:</b></p>
 * <pre> This class serves as a controller class for the chaos game. It is used to describe the chaos game by
 * containing a list of transformations, and the minimum and maximum coordinates of the canvas.
 */
public class ChaosGameDescription {
    private List<Transform2D> transforms;
    private Vector2D minCoords;
    private Vector2D maxCoords;

    /**
     * <h2>Constructor for the ChaosGameDescription class.<h2/>
     * <p>It takes a list of transformations and the minimum and maximum,
     * <p/>
     *
     * @param transforms
     * @param minCoords
     * @param maxCoords
     */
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