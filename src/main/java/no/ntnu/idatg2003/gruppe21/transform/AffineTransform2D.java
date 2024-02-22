package no.ntnu.idatg2003.gruppe21.transform;

import no.ntnu.idatg2003.gruppe21.math_classes.Matrix2x2;
import no.ntnu.idatg2003.gruppe21.math_classes.Vector2D;
/*
This code has been modified with the help from ChatGPT for help with mathematical expressions
 there is also used copilot for documentation. other resources are DeepL.com for translation
 */


/**
 * <h2>AffineTransformation</h2>
 *  <p>This class represents linear transformations </p>
 *  The class deals with linear transformations and considers all linear operations such as:
 *  rotation, scaling, skewing and translation.
 *
 * <p><b>Mathematical explanation:</b>
 * <p>
 * An affine transformation is any transformation that preserves collinearity
 * (i.e., all points lying on a line initially still lie on a line after transformation) and ratios of distances
 * (e.g., the midpoint of a line segment remains the midpoint after transformation).
 * In this sense, affine indicates a special class of projective transformations that do not move any objects from
 * the affine space R^3 to the plane at infinity or conversely. .</p>
 *  See link for more information about Affine Transformations
 *  <href=<a href="https://mathworld.wolfram.com/AffineTransformation.html"> At Wolfram Alpha </a>>
 *<p><b>Usage:</b>
 * this class implements transform2D interface for beeing able to use matrix and vector for the transformation
 * this is expressed in matrix multiplication and translation through vector addition
 * </p>
 */
public class AffineTransform2D implements Transform2D {
    private Matrix2x2 matrix;
    private Vector2D vector;

    /**
     * Constructs a new AffineTransform2D with the given matrix and vector.
     * it initializes an object of the class with the given matrix and vector
     * @param matrix
     * @param vector
     */
    public AffineTransform2D(Matrix2x2 matrix, Vector2D vector) {
        this.matrix = matrix;
        this.vector = vector;
    }

    /**
     * This method transforms a 2D point using the affine transformation. and its possible to use the methods
     * from the superclass <u>Vector2D</u>. this method is possible because vector2D is public and transform is made
     * abstract in the interface Transform2D.
     *
     * @param point
     * @return
     */
    @Override
    public Vector2D transform(Vector2D point) {
        // Implement affine transformation here
        return new Vector2D(
                matrix.getA00() * point.getX0() + matrix.getA01() * point.getX1() + vector.getX0(),
                matrix.getA10() * point.getX0() + matrix.getA11() * point.getX1() + vector.getX1()
        );
        // this code has been modified with the help from ChatGPT for help with mathematical expressions
    }

}
