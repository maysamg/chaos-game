package no.ntnu.idatg2003.gruppe21.model.math_classes;

/**
 * <h2>Complex Class</h2>
 *  <p>This class represent complex class that extends <u>Vector2D</u>
 *  which means that this class have the possibility to use the methods from the superclass.
 *  Complex is responsible for the complex numbers and the methods that are used to calculate the complex numbers
 *  and save the real and imaginary part of the complex number in 2 dimentions
 *
 <p><b>Usage:</b> This class allows for the creation, manipulation, and mathematical
 * operations involving complex numbers, such as addition, subtraction, multiplication,
 * and division, in addition to providing methods for calculating the magnitude and angle
 * of the complex number in polar form.</p>
 * <p>
 *     will be relevant when it comes to the Julia Transformation
 * </p>
 *
 *
 */
public class Complex extends Vector2D {

    /**
     * Constructs a new Complex object representing a complex number with specified real and imaginary parts.
     *
     * @param realPart     The real part of the complex number, corresponding to the 'x' component in a 2D space.
     * @param imaginaryPart The imaginary part of the complex number, corresponding to the 'y' component in a 2D space.
     */
    public Complex(double realPart, double imaginaryPart) {
        super(realPart, imaginaryPart);
    }

    /**
     * Calculates and returns the principal square root of this complex number.
     * The square root of a complex number is defined here as sqrt(re^2 + im^2),
     * where re is the real part and im is the imaginary part of the complex number.
     *
     * @return A new Complex object representing the square root of this complex number.
     */
    public Complex sqrt() {
        double magnitude = Math.sqrt(Math.sqrt(getX0() * getX0() + getX1() * getX1()));
        double angle = Math.atan2(getX1(), getX0()) / 2.0;

        return new Complex(magnitude * Math.cos(angle), magnitude * Math.sin(angle));
    }

    /**
     * Retrieves the real part of this complex number.
     *
     * @return The real part of the complex number.
     */
    public double getRealPart() {
        return getX0();
    }

    /**
     * Retrieves the imaginary part of this complex number.
     *
     * @return The imaginary part of the complex number.
     */
    public double getImaginaryPart() {
        return getX1();
    }

}