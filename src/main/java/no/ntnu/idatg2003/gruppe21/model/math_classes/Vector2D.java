package no.ntnu.idatg2003.gruppe21.model.math_classes;


/**
 * <h2>Vector2D Class</h2>
 * <p>This class represents a 2D vector with x and y components.</p>
 *
 * <p><b>Usage:</b></p>
 * <pre>
 * Vector2D vector = new Vector2D(1.0, 2.0);
 * </pre>
 *
 * <p><b>Features:</b></p>
 * <ul>
 *   <li>Addition of two vectors</li>
 *   <li>Subtraction of two vectors</li>
 *   <li>Scalar multiplication</li>
 * </ul>
 *
 * <p>For more information, visit the <a href="https://example.com">official documentation</a>.</p>
 */
public class Vector2D {
    private double x0;
    private double x1;

    /**
     * Constructs a new Vector2D with the given components. this method also contains verification of the input
     * the verification is done by checking if the input is NaN or infinite.
     * NaN means not a number and verifies if the input is a number or not which means that if the input
     * for example is a string it will return NaN. and the same goes for infinite which means that if the input is
     * infinite it will return infinite. this will have the effect that the input will be verified and if the input does
     * not meet the requirements it will throw an exception.
     * @param x0 The first component of the vector.
     * @param x1 The second component of the vector.
     * @throws IllegalArgumentException If the components are NaN or infinite.
     *
     *
     */
    public Vector2D(double x0, double x1) {
        if(Double.isNaN(x0) || Double.isNaN(x1) || Double.isInfinite(x0) || Double.isInfinite(x1)) {
            throw new IllegalArgumentException("The components of the vector cannot be NaN or infinite.");

        }
        this.x0 = x0;
        this.x1 = x1;
    }


    public double getX0() {
        return x0;
    }


    public double getX1() {
        return x1;
    }

    /**
     * This method adds two vectors together.
     * @param other The vector to be added to this vector.
     */
    public Vector2D add(Vector2D other) {
        return new Vector2D(this.x0 + other.x0, this.x1 + other.x1);
    }

    /**
     * Subtracts a vector from this vector.
     * @param other The vector to be subtracted from this vector.
     * @return result of the subtraction as a new Vector2D.
     */
    public Vector2D subtract(Vector2D other) {
        return new Vector2D(this.x0 - other.x0, this.x1 - other.x1);
    }



}
