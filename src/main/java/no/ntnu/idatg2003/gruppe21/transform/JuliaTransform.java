package no.ntnu.idatg2003.gruppe21.transform;

import no.ntnu.idatg2003.gruppe21.math_classes.Complex;
import no.ntnu.idatg2003.gruppe21.math_classes.Vector2D;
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

    public JuliaTransform(Complex point, int c) {
        this.point = point;
        this.c = c;
    }

    @Override
    public Vector2D transform(Vector2D point) {

        // Implement Julia transformation here
        // This is a placeholder as the actual Julia transformation needs a complex formula
        return new Vector2D(
                this.point.getRealPart() * point.getX0() - this.c * this.point.getImaginaryPart() * point.getX1(),
                this.c * this.point.getImaginaryPart() * point.getX0() + this.point.getRealPart() * point.getX1()
        );
        // this code has been modified with the help from ChatGPT for help with mathematical expressions
    }
}