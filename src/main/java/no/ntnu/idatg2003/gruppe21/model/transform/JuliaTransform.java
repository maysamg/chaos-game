package no.ntnu.idatg2003.gruppe21.model.transform;

import no.ntnu.idatg2003.gruppe21.model.math_classes.Complex;
import no.ntnu.idatg2003.gruppe21.model.math_classes.Vector2D;

/**
 * <h2>Julia Transformation class </h2>
 *  <p></p>
 *
 *
 * <p><b>Mathematical explanation:</b>
 * <p>
 * "The Julia set, named after Gaston Maurice Julia (1893-1978), a student of Poincaré,
 * is a collection of bounded solutions to a complex mapping that form a pattern that, when enlarged again and again,
 * always has the same shape as the starting point, with dimension between 1 and 2. Many Julia sets are Cantor sets.
 * sin(Z), cos(Z) and exp(Z) can also be Julia sets, where Z is a complex number."
 * <href=<a href="https://www.mn.uio.no/ibv/tjenester/kunnskap/plantefys/matematikk/forkurs1.pdf"> reference from
 * pdf. site 294</a>>.</p>
 *
 *<p><b>Usage:</b>
 * </p>
 */
public class JuliaTransform implements Transform2D {
    private Complex point;
    private int c;
    /**
     * Constructs a JuliaTransform with a specified complex point and an integer.
     * The complex point represents the constant 'c' in the Julia set formula, and the
     * purpose of the integer parameter is unclear in this context, potentially a mistake
     * or a placeholder for future functionality.
     *
     * @param point The complex constant 'c' used in the Julia set iteration.
     * @param c An integer, the usage of which is not clear from the context.
     */
    public JuliaTransform(Complex point, int c) {
        this.point = point;
        this.c = c;
    }
    /**
     * Returns the complex constant 'c' used in the Julia set iteration.
     *
     * @return The complex point representing the constant 'c'.
     */
    public Complex getPoint() {
        return point;
    }
    /**
     * Returns the integer value associated with this transformation.
     * The significance of this value is not specified.
     *
     * @return An integer value whose purpose is unclear.
     */
    public int getC() {
        return c;
    }

    @Override
    public Vector2D transform(Vector2D point) {
        Complex z = new Complex(point.subtract(this.point).getX0(), point.subtract(this.point).getX1());
        double x = z.getX0();
        double y = z.getX1();

        double magnitude = Math.sqrt(x * x + y * y);

        double realPart = Math.sqrt((magnitude + x) / 2);
        double imaginaryPart =  Math.sqrt((magnitude - x) / 2);

        return new Complex(realPart, imaginaryPart);
    }
}
