


package no.ntnu.idatg2003.gruppe21.math_classes;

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
     * Constructs a complex number with a real and imaginary part.
     * Here we call the superclass constructor with the real and imaginary part as arguments.
     *
     * @param realPart     The real part of the complex number.
     * @param imaginaryPart the imaginary part of the complex number.
     */

    // has been helped by chatGPT for mathematical expressions and codes
    public Complex(double realPart, double imaginaryPart) {
        super(realPart, imaginaryPart);
    }

    /**
     * calculates the square of the complex number.
     *
     * @return The square of the complex number.
     */
    public Complex sqrt() {
        double magnitude = Math.sqrt(Math.sqrt(getX0() * getX0() + getX1() * getX1()));
        double angle = Math.atan2(getX1(), getX0()) / 2.0;

        return new Complex(magnitude * Math.cos(angle), magnitude * Math.sin(angle));
    }
    // this method has been helped by chatGPT for mathematical expressions and codes

    public double getRealPart() {
        return getX0();
    }


    public double getImaginaryPart() {
        return getX1();
    }


}





