package no.ntnu.idatg2003.gruppe21.transform;

import no.ntnu.idatg2003.gruppe21.math_classes.Matrix2x2;
import no.ntnu.idatg2003.gruppe21.math_classes.Vector2D;
/*
This code has been modified with the help from ChatGPT for help with mathematical expressions
 there is also used copilot for documentation. other resources are DeepL.com for translation
 */


/**
 * A class that represents an affine transformation in 2D space.
 * The transformation is represented by a 2x2 matrix and a 2D vector.
 * This class implements the Transform2D interface.
 * Which means that transform2d must have functions to be able to transform 2D vectors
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
     * Transforms the given 2D point implementing the  actual affine transformation.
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
