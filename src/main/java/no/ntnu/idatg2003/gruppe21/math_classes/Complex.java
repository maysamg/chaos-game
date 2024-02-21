package no.ntnu.idatg2003.gruppe21.math_classes;

/**
 * Represents a complex number with real and imaginary parts.
 * Extends Vector2D where x0 represents the real part, and x1 represents the imaginary part.
 */
public class Complex extends Vector2D {

    /**
     * Constructs a Complex number with specified real and imaginary parts.
     *
     * @param realPart The real part of the complex number.
     * @param imaginaryPart The imaginary part of the complex number.
     */
    public Complex(double realPart, double imaginaryPart) {
        super(realPart, imaginaryPart);
    }

    /**
     * Calculates the square root of this complex number.
     *
     * @return A new Complex instance representing the square root of this complex number.
     */
    public Complex sqrt() {
        double magnitude = Math.sqrt(getX0() * getX0() + getX1() * getX1());
        double realPart = Math.sqrt((magnitude + getX0()) / 2);
        double imaginaryPart = Math.signum(getX1()) * Math.sqrt((magnitude - getX0()) / 2);
        return new Complex(realPart, imaginaryPart);
    }

    /**
     * Gets the real part of this complex number.
     *
     * @return The real part of this complex number.
     */
    public double getRealPart() {
        return getX0();
    }

    /**
     * Gets the imaginary part of this complex number.
     *
     * @return The imaginary part of this complex number.
     */
    public double getImaginaryPart() {
        return getX1();
    }

    // Additional methods specific to complex numbers can be added here.
}
