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
    private double x0; // First component of the vector, typically the x-coordinate.
    private double x1; // Second component of the vector, typically the y-coordinate.

    /**
     * Constructs a new Vector2D with specified x and y components.
     *
     * @param x0 The x-component of the vector.
     * @param x1 The y-component of the vector.
     * @throws IllegalArgumentException If either component is NaN or infinite, ensuring all vectors have valid numerical coordinates.
     */
    public Vector2D(double x0, double x1) {
        if (Double.isNaN(x0) || Double.isNaN(x1) || Double.isInfinite(x0) || Double.isInfinite(x1)) {
            throw new IllegalArgumentException("The components of the vector cannot be NaN or infinite.");
        }
        this.x0 = x0;
        this.x1 = x1;
    }

    /**
     * Returns the x-component of this vector.
     *
     * @return The x-component of the vector.
     */
    public double getX0() {
        return x0;
    }

    /**
     * Returns the y-component of this vector.
     *
     * @return The y-component of the vector.
     */
    public double getX1() {
        return x1;
    }

    /**
     * Adds this vector to another vector and returns the resulting vector.
     *
     * @param other The vector to add to this vector.
     * @return A new Vector2D that is the sum of this vector and the other vector.
     */
    public Vector2D add(Vector2D other) {
        return new Vector2D(this.x0 + other.x0, this.x1 + other.x1);
    }

    /**
     * Subtracts another vector from this vector and returns the resulting vector.
     *
     * @param other The vector to subtract from this vector.
     * @return A new Vector2D that is the result of subtracting the other vector from this vector.
     */
    public Vector2D subtract(Vector2D other) {
        return new Vector2D(this.x0 - other.x0, this.x1 - other.x1);
    }
}