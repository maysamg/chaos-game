package no.ntnu.idatg2003.gruppe21.model.math_classes;
/**
 * <h2>Matrix2x2 class</h2>
 *  <p>This class represent <u>Vector2D</u>
 *  which means that this class have the possibility to use the methods from the superclass.
 *  Complex is responsible for the complex numbers and the methods that are used to calculate the complex numbers.
 *  and save the real and imaginary part of the complex number in 2 dimentions
 *
 *   <p><b>Usage:</b></p>
 *   <pre>
 *
 *   </pre>
 *
 *   <p><b>Features:</b></p>
 *   <ul>
 *     <li></li>
 *     <li>Subtraction of two vectors</li>
 *     <li>Scalar multiplication</li>
 *   </ul>
 */
public class Matrix2x2 {
    private double a00, a01;
    private double a10, a11;

    /**
     * Konstruerer en ny Matrix2x2-instans.
     * @param a00 Elementet i første rad og første kolonne.
     * @param a01 Elementet i første rad og andre kolonne.
     * @param a10 Elementet i andre rad og første kolonne.
     * @param a11 Elementet i andre rad og andre kolonne.
     */
    public Matrix2x2(double a00, double a01, double a10, double a11) {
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
