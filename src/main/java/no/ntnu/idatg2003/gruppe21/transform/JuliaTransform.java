package no.ntnu.idatg2003.gruppe21.transform;

import no.ntnu.idatg2003.gruppe21.math_classes.Complex;
import no.ntnu.idatg2003.gruppe21.math_classes.Vector2D;

public class JuliaTransform implements Transform2D {
    private Complex point;
    private int sign;

    public JuliaTransform(Complex point, int sign) {
        this.point = point;
        this.sign = sign;
    }

    @Override
    public Vector2D transform(Vector2D point) {
        // Implement Julia transformation here
        // This is a placeholder as the actual Julia transformation needs a complex formula
        return new Vector2D(
                this.point.getRealPart() * point.getX0() - this.sign * this.point.getImaginaryPart() * point.getX1(),
                this.sign * this.point.getImaginaryPart() * point.getX0() + this.point.getRealPart() * point.getX1()
        );
        // this code has been modified with the help from ChatGPT for help with mathematical expressions
    }
}
