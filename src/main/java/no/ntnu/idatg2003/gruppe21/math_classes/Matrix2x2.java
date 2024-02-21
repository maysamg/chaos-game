package no.ntnu.idatg2003.gruppe21.math_classes;

public class Matrix2x2 {
    private double a00, a01, a10, a11;

    public Matrix2x2(double a00, double a01, double a10, double a11) {
        validateMatrixElements(a00, a01, a10, a11);
        this.a00 = a00;
        this.a01 = a01;
        this.a10 = a10;
        this.a11 = a11;
    }

    private void validateMatrixElements(double... elements) {
        for (double element : elements) {
            if (Double.isNaN(element)) {
                throw new IllegalArgumentException("Matriseelementene kan ikke være NaN.");
            }
        }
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


    /**
     * Multipliserer denne matrisen med en Vector2D.
     * @param vector Vektoren som skal multipliseres med matrisen.
     * @return Resultatet av multiplikasjonen som en ny Vector2D.
     */
    public Vector2D multiply(Vector2D vector) {
        return new Vector2D(
                a00 * vector.getX0() + a01 * vector.getX1(),
                a10 * vector.getX0() + a11 * vector.getX1()
        );
    }
    //TODO: Spør om metoden er riktig implementert

    // Andre metoder for matriseoperasjoner kan legges til her, som for eksempel determinant, invers, addisjon, subtraksjon, etc.
}













