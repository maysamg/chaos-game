


package no.ntnu.idatg2003.gruppe21.math_classes;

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
    // this code has been helped by chatGPT for mathematical expressions and codes
    /**
     *Gets the real part of the complex number.
     * @return The real part.
     */
    public double getRealPart() {
        return getX0();
    }

    /**
     * gets the imaginary part of the complex number.
     * @return Den imaginære delen.
     */
    public double getImaginaryPart() {
        return getX1();
    }


}





