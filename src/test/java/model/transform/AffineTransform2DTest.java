package model.transform;

import no.ntnu.idatg2003.gruppe21.model.math_classes.Matrix2x2;
import no.ntnu.idatg2003.gruppe21.model.math_classes.Vector2D;
import no.ntnu.idatg2003.gruppe21.model.transform.AffineTransform2D;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
//inspired by ChatGPT
import static org.junit.jupiter.api.Assertions.*;

class AffineTransform2DTest {
    private AffineTransform2D transform;
    private Matrix2x2 matrix;
    private Vector2D translation;
    private Vector2D point;

    @BeforeEach
    void setUp() {
        // Definerer en matrise og en translasjonsvektor for en affine transformasjon
        matrix = new Matrix2x2(1, 2, 3, 4);
        translation = new Vector2D(5, 6);
        transform = new AffineTransform2D(matrix, translation);

        // Et punkt som skal transformeres
        point = new Vector2D(1, 1);
    }

    @Test
    void transform_shouldApplyAffineTransformToVector() {
        // Utfører transformasjonen på punktet
        Vector2D transformedPoint = transform.transform(point);

        // Beregner forventede verdier for transformasjonen
        double expectedX = matrix.getA00() * point.getX0() + matrix.getA01() * point.getX1() + translation.getX0();
        double expectedY = matrix.getA10() * point.getX0() + matrix.getA11() * point.getX1() + translation.getX1();

        // Verifiserer at transformasjonen gir de forventede verdiene
        assertEquals(expectedX, transformedPoint.getX0(), "Transformasjonen av x-komponenten er feil.");
        assertEquals(expectedY, transformedPoint.getX1(), "Transformasjonen av y-komponenten er feil.");
    }
}
