package no.ntnu.idatg2003.gruppe21.model.game_logic;

import no.ntnu.idatg2003.gruppe21.model.math_classes.Vector2D;
import no.ntnu.idatg2003.gruppe21.model.transform.AffineTransform2D;
import no.ntnu.idatg2003.gruppe21.model.transform.Transform2D;

import java.util.Arrays;
import java.util.List;

/**
 * A factory class for creating predefined ChaosGameDescription objects.
 * This class provides static methods to instantiate specific Chaos Game configurations
 * such as the Sierpinski Triangle, Barnsley Fern, and Julia Sets.
 */
public class ChaosGameDescriptionFactory {

    /**
     * Creates a ChaosGameDescription for the Sierpinski Triangle fractal.
     * The Sierpinski Triangle is a well-known fractal described by recursively subdividing
     * a triangle into smaller triangles.
     *
     * @return A ChaosGameDescription configured for generating the Sierpinski Triangle.
     */
    public static ChaosGameDescription createSierpinskiTriangle() {
        List<Transform2D> transforms = Arrays.asList(
                new AffineTransform2D(0.5, 0, 0, 0.5, 0, 0),
                new AffineTransform2D(0.5, 0, 0, 0.5, 0.5, 0),
                new AffineTransform2D(0.5, 0, 0, 0.5, 0.25, 0.5)
        );
        Vector2D minCoords = new Vector2D(0, 0);
        Vector2D maxCoords = new Vector2D(1, 1);
        return new ChaosGameDescription(transforms, minCoords, maxCoords);
    }

    /**
     * Creates a ChaosGameDescription for the Barnsley Fern fractal.
     * The Barnsley Fern is a fractal that mimics the natural appearance of a fern leaf.
     * It is generated using a set of affine transformations.
     *
     * @return A ChaosGameDescription configured for generating the Barnsley Fern.
     */
    public static ChaosGameDescription createBarnsleyFern() {
        // Placeholder for transformations; should be defined based on the specifics of the Barnsley Fern.
        List<Transform2D> transforms = Arrays.asList(
                // Define transformations here based on actual values for Barnsley Fern
        );
        Vector2D minCoords = new Vector2D(-2.1820, 0);
        Vector2D maxCoords = new Vector2D(2.6558, 9.9983);
        return new ChaosGameDescription(transforms, minCoords, maxCoords);
    }

    /**
     * Creates a ChaosGameDescription for a Julia Set fractal, given a complex constant.
     * Julia Sets are complex fractals that produce intricate and beautiful patterns.
     *
     * @param c A Vector2D representing the complex constant used in the transformation formula of the Julia Set.
     * @return A ChaosGameDescription configured for generating a Julia Set fractal.
     */
    public static ChaosGameDescription createJuliaSet(Vector2D c) {
        // Placeholder for transformations; should be based on the complex constant 'c'.
        List<Transform2D> transforms = Arrays.asList(
                // Define transformations for a Julia Set based on the complex number 'c'
        );
        Vector2D minCoords = new Vector2D(-1.5, -1.5);
        Vector2D maxCoords = new Vector2D(1.5, 1.5);
        return new ChaosGameDescription(transforms, minCoords, maxCoords);
    }
}
