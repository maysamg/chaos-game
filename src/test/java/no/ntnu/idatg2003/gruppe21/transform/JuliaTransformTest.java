package no.ntnu.idatg2003.gruppe21.transform;

<<<<<<< HEAD
import no.ntnu.idatg2003.gruppe21.math_classes.Complex;
import no.ntnu.idatg2003.gruppe21.math_classes.Vector2D;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
//inspired by ChatGPT
class JuliaTransformTest {
    private JuliaTransform transform;
    private Complex juliaPoint;
    private int sign;
    private Vector2D inputPoint;

    @BeforeEach
    void setUp() {
        // Definerer en kompleks punkt og sign for JuliaTransform
        juliaPoint = new Complex(0.355, 0.355);
        sign = 1; // Kan også teste med -1 for å se hvordan det påvirker transformasjonen
        transform = new JuliaTransform(juliaPoint, sign);

        // Definerer et punkt som skal transformeres
        inputPoint = new Vector2D(0.5, 0.5);
    }

    @Test
    void transform_shouldApplyJuliaTransformation() {
        // Utfører Julia-transformasjonen på inputPoint
        Vector2D transformedPoint = transform.transform(inputPoint);

        // Beregner forventede verdier basert på den gitt Julia-transformasjonsformelen
        double expectedX = juliaPoint.getRealPart() * inputPoint.getX0() - sign * juliaPoint.getImaginaryPart() * inputPoint.getX1();
        double expectedY = sign * juliaPoint.getImaginaryPart() * inputPoint.getX0() + juliaPoint.getRealPart() * inputPoint.getX1();

        // Verifiserer at transformasjonen gir de forventede verdiene
        assertEquals(expectedX, transformedPoint.getX0(), 0.0001, "Transformasjonen av x-komponenten er feil.");
        assertEquals(expectedY, transformedPoint.getX1(), 0.0001, "Transformasjonen av y-komponenten er feil.");
    }

    // Tillegg: Du kan legge til flere tester for å håndtere ulike tilfeller, som ulike sign verdier og ulike komplekse punkter.
}
=======
import org.junit.jupiter.api.BeforeEach;

import no.ntnu.idatg2003.gruppe21.math_classes.Complex;
import no.ntnu.idatg2003.gruppe21.math_classes.Vector2D;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;





    class JuliaTransformTest {


        @Test
        void transform_positiveScenario() {
            // Act
            Complex complexPoint = new Complex(0.3 , 0.6);
            JuliaTransform juliaTransform = new JuliaTransform(complexPoint, 1);
            Vector2D originalPoint = new Vector2D(0.4  , 0.2);
            Vector2D transformedPoint = juliaTransform.transform(originalPoint);

            // Assert
            assertEquals(0.5061178531536732, transformedPoint.getX0(), "The X component of the transformed point should be correct.");
            assertEquals(0.3951648786024423, transformedPoint.getX1(), "The Y component of the transformed point should be correct.");

            // Arrange (Typically used for setup, shown here for demonstration according to your request)
        }

        @Test
        void transform_negativeScenario() {
            // Act
            Complex complexPoint = new Complex(0.1, -1);
            JuliaTransform juliaTransform = new JuliaTransform(complexPoint, -1);
            Vector2D originalPoint = new Vector2D(-2, -3);
            Vector2D transformedPoint = juliaTransform.transform(originalPoint);

            // Assert
            assertNotEquals(0, transformedPoint.getX0(), "The X component should not incorrectly be 0.");
            assertNotEquals(0, transformedPoint.getX1(), "The Y component should not incorrectly be 0.");


        }
    }

>>>>>>> New_Changes
