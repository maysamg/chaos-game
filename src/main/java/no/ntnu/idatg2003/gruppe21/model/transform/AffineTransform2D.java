package no.ntnu.idatg2003.gruppe21.model.transform;

/*
This code has been modified with the help from ChatGPT for help with mathematical expressions
 there is also used copilot for documentation. other resources are DeepL.com for translation
 */


import no.ntnu.idatg2003.gruppe21.model.math_classes.Matrix2x2;
import no.ntnu.idatg2003.gruppe21.model.math_classes.Vector2D;

/**
 * <h2>AffineTransformation</h2>
 *  <p>This class represents linear transformations </p>
 *  The class deals with linear transformations and considers all linear operations such as:
 *  rotation, scaling, skewing and translation.
 *
 * <p><b>Mathematical explanation:</b>
 * <p>
 * An affine transformation is any transformation that preserves collinearity
 * (i.e., all points lying on a line initially still lie on a line after transformation) and ratios of distances
 * (e.g., the midpoint of a line segment remains the midpoint after transformation).
 * In this sense, affine indicates a special class of projective transformations that do not move any objects from
 * the affine space R^3 to the plane at infinity or conversely. .</p>
 *  See link for more information about Affine Transformations
 *  <href=<a href="https://mathworld.wolfram.com/AffineTransformation.html"> At Wolfram Alpha </a>>
 *<p><b>Usage:</b>
 * this class implements transform2D interface for beeing able to use matrix and vector for the transformation
 * this is expressed in matrix multiplication and translation through vector addition
 * </p>
 */
public class AffineTransform2D implements Transform2D {
    private Matrix2x2 matrix;
    private Vector2D vector;

    public AffineTransform2D(double a00, double a01, double a10, double a11, double x0, double x1) {
        this.matrix = new Matrix2x2(a00, a01, a10, a11);
        this.vector = new Vector2D(x0, x1);
    }

    public double getA() {
        return matrix.getA00();
    }

    public double getB() {
        return matrix.getA01();
    }

    public double getC() {
        return matrix.getA10();
    }

    public double getD() {
        return matrix.getA11();
    }

    public double getE() {
        return vector.getX0();
    }

    public double getF() {
        return vector.getX1();
    }

    @Override
    public Vector2D transform(Vector2D point) {
        return new Vector2D(
                matrix.getA00() * point.getX0() + matrix.getA01() * point.getX1() + vector.getX0(),
                matrix.getA10() * point.getX0() + matrix.getA11() * point.getX1() + vector.getX1()
        );
    }
}






/*
public class AffineTransform2D implements Transform2D {
    private Matrix2x2 matrix;
    private Vector2D vector;


    public AffineTransform2D(double doubleParam, double param, double v, double doubleParam1, double param1, double v1) {
        this.matrix = matrix;
        this.vector = vector;
    }


    @Override
    public Vector2D transform(Vector2D point) {
        // Implement affine transformation here
        return new Vector2D(
                matrix.getA00() * point.getX0() + matrix.getA01() * point.getX1() + vector.getX0(),
                matrix.getA10() * point.getX0() + matrix.getA11() * point.getX1() + vector.getX1()
        );
        // this code has been modified with the help from ChatGPT for help with mathematical expressions
    }

}
*/
