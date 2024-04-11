package no.ntnu.idatg2003.gruppe21.model.math_classes;

/**
 * Represents a 2x2 matrix which is often used in mathematical computations involving linear transformations
 * in two-dimensional space. This class supports operations like matrix-vector multiplication which are essential
 * for applications in computer graphics, physics simulations, and other fields where linear algebra is used.
 *
 * <p>Each instance of Matrix2x2 holds four elements representing the coefficients of the matrix:</p>
 * <ul>
 *     <li>a00 - top left</li>
 *     <li>a01 - top right</li>
 *     <li>a10 - bottom left</li>
 *     <li>a11 - bottom right</li>
 * </ul>
 *
 * <p>This structure allows for basic linear transformations including rotations, scaling, and shearing.</p>
 */
public class Matrix2x2 {
    private double a00, a01; // Elements of the first row
    private double a10, a11; // Elements of the second row

    /**
     * Constructs a 2x2 matrix with explicitly specified elements. This constructor initializes the matrix
     * with the provided values corresponding to each element in the 2x2 matrix.
     *
     * @param a00 the element at row 1, column 1 of the matrix
     * @param a01 the element at row 1, column 2 of the matrix
     * @param a10 the element at row 2, column 1 of the matrix
     * @param a11 the element at row 2, column 2 of the matrix
     */
    public Matrix2x2(double a00, double a01, double a10, double a11) {
        this.a00 = a00;
        this.a01 = a01;
        this.a10 = a10;
        this.a11 = a11;
    }

    /**
     * Returns the element at row 1, column 1 of the matrix.
     *
     * @return the double value at row 1, column 1
     */
    public double getA00() {
        return a00;
    }

    /**
     * Returns the element at row 1, column 2 of the matrix.
     *
     * @return the double value at row 1, column 2
     */
    public double getA01() {
        return a01;
    }

    /**
     * Returns the element at row 2, column 1 of the matrix.
     *
     * @return the double value at row 2, column 1
     */
    public double getA10() {
        return a10;
    }

    /**
     * Returns the element at row 2, column 2 of the matrix.
     *
     * @return the double value at row 2, column 2
     */
    public double getA11() {
        return a11;
    }

    /**
     * Multiplies this matrix by a specified {@link Vector2D} object and returns the resulting {@link Vector2D} object.
     * This method is used to apply the linear transformation defined by this matrix to a two-dimensional vector.
     *
     * @param vector the Vector2D to be multiplied by this matrix
     * @return a new Vector2D that is the result of multiplying this matrix by the specified vector
     */
    public Vector2D multiply(Vector2D vector) {
        return new Vector2D(
                a00 * vector.getX0() + a01 * vector.getX1(),
                a10 * vector.getX0() + a11 * vector.getX1()
        );
    }
}
