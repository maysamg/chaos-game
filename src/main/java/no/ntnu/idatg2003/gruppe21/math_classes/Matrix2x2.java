package no.ntnu.idatg2003.gruppe21.math_classes;
public class Matrix2x2 {
    private double a00, a01, a10, a11;

    public Matrix2x2(double a00, double a01, double a10, double a11) {
        this.a00 = a00;
        this.a01 = a01;
        this.a10 = a10;
        this.a11 = a11;
    }

    public Vector2D multiply(Vector2D vector) {
        if (vector == null) {
            throw new IllegalArgumentException("Vector argument for multiply cannot be null");
        }
        return new Vector2D(
                a00 * vector.getX0() + a01 * vector.getX1(),
                a10 * vector.getX0() + a11 * vector.getX1()
        );
    }
}
/*public class Matrix2x2 {
    private double a00, a01, a10, a11;

    public Matrix2x2(double a00, double a01, double a10, double a11) {
        // Sjekker for ugyldige verdier
        if (a00 == 0 && a01 == 0 && a10 == 0 && a11 == 0) {
            throw new IllegalArgumentException("Matriseelementene kan ikke alle være null.");
        }
        this.a00 = a00;
        this.a01 = a01;
        this.a10 = a10;
        this.a11 = a11;
    }

    public double getA00() {
        return a00;
    }

    public double getA01() {
        return a01;
    }

    public double getA10() {
        return a10;
    }

    public double getA11() {
        return a11;
    }

    public Matrix2x2 add(Matrix2x2 other) {
        return new Matrix2x2(
                this.a00 + other.a00,
                this.a01 + other.a01,
                this.a10 + other.a10,
                this.a11 + other.a11
        );
    }

    public Matrix2x2 subtract(Matrix2x2 other) {
        return new Matrix2x2(
                this.a00 - other.a00,
                this.a01 - other.a01,
                this.a10 - other.a10,
                this.a11 - other.a11
        );
    }

    public Matrix2x2 multiply(Matrix2x2 other) {
        return new Matrix2x2(
                this.a00 * other.a00 + this.a01 * other.a10,
                this.a00 * other.a01 + this.a01 * other.a11,
                this.a10 * other.a00 + this.a11 * other.a10,
                this.a10 * other.a01 + this.a11 * other.a11
        );
    }

    public Vector2D multiply(Vector2D vector) {
        return new Vector2D(
                this.a00 * vector.getX0() + this.a01 * vector.getX1(),
                this.a10 * vector.getX0() + this.a11 * vector.getX1()
        );
    }

    public double determinant() {
        return this.a00 * this.a11 - this.a01 * this.a10;
    }

    // Eventuelt andre nyttige metoder som inverse() basert på determinanten, osv.
}

 */
