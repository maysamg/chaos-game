package no.ntnu.idatg2003.gruppe21.math_classes;
public class Complex extends Vector2D {
    public Complex(double realPart, double imaginaryPart) {
        super(realPart, imaginaryPart);
    }

    public Complex sqrt() {
        double real = getX0();
        double imaginary = getX1();

        if (real == 0 && imaginary == 0) {
            return new Complex(0, 0);
        }

        double magnitude = Math.hypot(real, imaginary);
        double angle = Math.atan2(imaginary, real) / 2.0;

        return new Complex(
                Math.sqrt(magnitude) * Math.cos(angle),
                Math.sqrt(magnitude) * Math.sin(angle)
        );
    }
}
/*public class Complex extends Vector2D {
    public Complex(double realPart, double imaginaryPart) {
        super(realPart, imaginaryPart);
    }

    public double getRealPart() {
        return getX0();
    }

    public double getImaginaryPart() {
        return getX1();
    }

    public Complex add(Complex other) {
        return new Complex(this.getRealPart() + other.getRealPart(), this.getImaginaryPart() + other.getImaginaryPart());
    }

    public Complex subtract(Complex other) {
        return new Complex(this.getRealPart() - other.getRealPart(), this.getImaginaryPart() - other.getImaginaryPart());
    }

    public Complex multiply(Complex other) {
        double real = this.getRealPart() * other.getRealPart() - this.getImaginaryPart() * other.getImaginaryPart();
        double imaginary = this.getRealPart() * other.getImaginaryPart() + this.getImaginaryPart() * other.getRealPart();
        return new Complex(real, imaginary);
    }

    public Complex divide(Complex other) {
        double denominator = other.getRealPart() * other.getRealPart() + other.getImaginaryPart() * other.getImaginaryPart();
        if (denominator == 0) throw new ArithmeticException("Divisjon med null er ikke tillatt.");

        double real = (this.getRealPart() * other.getRealPart() + this.getImaginaryPart() * other.getImaginaryPart()) / denominator;
        double imaginary = (this.getImaginaryPart() * other.getRealPart() - this.getRealPart() * other.getImaginaryPart()) / denominator;
        return new Complex(real, imaginary);
    }

    // Kvadratroten metoden som allerede er gitt
    @Override
    public Complex sqrt() {
        try {
            double x = getRealPart(); // den reelle delen
            double y = getImaginaryPart(); // den imaginære delen
            double modulus = Math.sqrt(x * x + y * y);

            double realPart = Math.sqrt((modulus + x) / 2);
            double imaginaryPart = Math.signum(y) * Math.sqrt((modulus - x) / 2);

            return new Complex(realPart, imaginaryPart);
        } catch (ArithmeticException e) {
            throw new ArithmeticException("Kan ikke beregne kvadratroten av komplekst tall: " + e.getMessage());
        }
    }
}

 */
