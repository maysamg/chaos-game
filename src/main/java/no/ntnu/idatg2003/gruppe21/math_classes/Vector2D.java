package no.ntnu.idatg2003.gruppe21.math_classes;

/**
 * A class that represents a 2D vector.
 */
public class Vector2D {
    private double x0, x1;

    /**
     * Constructs a new Vector2D with the given components.
     * @param x0 the x component
     * @param x1 the y component
     */
    public Vector2D(double x0, double x1) {
        this.x0 = validateComponent(x0);
        this.x1 = validateComponent(x1);
    }

    /**
     * Validates that the given component is not NaN.
     *
     * @param component the component to validate
     * @return The validated component.
     * @throws IllegalArgumentException if the component is NaN
     */
    private double validateComponent(double component) {
        if (Double.isNaN(component)) {
            throw new IllegalArgumentException("Komponentene i vektoren kan ikke være NaN.");
        }
        return component;
    }

    /**
     * Adds the given vector to this vector and returns the result as a new vector.
     *
     * @param other the vector to add
     * @return the resulting vector
     * @throws IllegalArgumentException if the other vector is null
     */
    public Vector2D add(Vector2D other) {
        if (other == null) {
            throw new IllegalArgumentException("Den andre vektoren kan ikke være null.");
        }
        return new Vector2D(this.x0 + other.x0, this.x1 + other.x1);
    }

    /**
     * Subtracts the given vector from this vector and returns the result as a new vector.
     *
     * @param other the vector to subtract
     * @return the resulting vector
     * @throws IllegalArgumentException if the other vector is null
     */
    public Vector2D subtract(Vector2D other) {
        if (other == null) {
            throw new IllegalArgumentException("Den andre vektoren kan ikke være null.");
        }
        return new Vector2D(this.x0 - other.x0, this.x1 - other.x1);
    }

    /**
     * Multiplies this vector with the given scalar and returns the result as a new vector.
     * @return the resulting vector
     */
    public double getX0() {
        return x0;
    }

    /**
     * Returns the x component of this vector.
     * @return the x component
     */
    public double getX1() {
        return x1;
    }

    // Eventuelle andre metoder som multiplikasjon med skalar, normalisering, etc., kan legges til her
}
