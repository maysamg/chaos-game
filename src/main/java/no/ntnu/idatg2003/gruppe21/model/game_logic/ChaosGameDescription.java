package no.ntnu.idatg2003.gruppe21.model.game_logic;

import no.ntnu.idatg2003.gruppe21.model.math_classes.Vector2D;
import no.ntnu.idatg2003.gruppe21.model.transform.Transform2D;

import java.util.List;

/**
 * Represents a description of a Chaos Game, defining the transformations
 * and the coordinate bounds within which the game operates.
 *
 * This class encapsulates all necessary data to describe a Chaos Game, including
 * the transformations applied during the game and the minimum and maximum coordinates
 * that define the boundary of the game area.
 */
public class ChaosGameDescription {

    /**
     * Minimum coordinates of the game area.
     */
    private Vector2D minCoords;

    /**
     * Maximum coordinates of the game area.
     */
    private Vector2D maxCoords;

    /**
     * List of transformations used in the Chaos Game.
     */
    private List<Transform2D> transforms;

    /**
     * Constructs a new ChaosGameDescription with specified transformations and boundary coordinates.
     *
     * @param transforms A list of Transform2D objects representing the transformations
     *                   to be applied in the Chaos Game.
     * @param minCoords  The minimum coordinates (Vector2D) of the game area.
     * @param maxCoords  The maximum coordinates (Vector2D) of the game area.
     */
    public ChaosGameDescription(List<Transform2D> transforms, Vector2D minCoords, Vector2D maxCoords) {
        this.transforms = transforms;
        this.minCoords = minCoords;
        this.maxCoords = maxCoords;
    }

    /**
     * Returns the list of transformations used in the Chaos Game.
     *
     * @return A list of Transform2D objects.
     */
    public List<Transform2D> getTransforms() {
        return transforms;
    }

    /**
     * Returns the minimum coordinates of the game area.
     *
     * @return A Vector2D representing the minimum coordinates.
     */
    public Vector2D getMinCoords() {
        return minCoords;
    }

    /**
     * Returns the maximum coordinates of the game area.
     *
     * @return A Vector2D representing the maximum coordinates.
     */
    public Vector2D getMaxCoords() {
        return maxCoords;
    }
}
