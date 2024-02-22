package no.ntnu.idatg2003.gruppe21.transform;

import org.junit.jupiter.api.BeforeEach;

import no.ntnu.idatg2003.gruppe21.math_classes.Complex;
import no.ntnu.idatg2003.gruppe21.math_classes.Vector2D;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;





    class JuliaTransformTest {


        @Test
        void transform_positiveScenario() {
            // Act
            Complex complexPoint = new Complex(1, 1);
            JuliaTransform juliaTransform = new JuliaTransform(complexPoint, 1);
            Vector2D originalPoint = new Vector2D(5, 3);
            Vector2D transformedPoint = juliaTransform.transform(originalPoint);

            // Assert
            assertEquals(2, transformedPoint.getX0(), "The X component of the transformed point should be correct.");
            assertEquals(8, transformedPoint.getX1(), "The Y component of the transformed point should be correct.");

            // Arrange (Typically used for setup, shown here for demonstration according to your request)
        }

        @Test
        void transform_negativeScenario() {
            // Act
            Complex complexPoint = new Complex(-1, -1);
            JuliaTransform juliaTransform = new JuliaTransform(complexPoint, -1);
            Vector2D originalPoint = new Vector2D(-2, -3);
            Vector2D transformedPoint = juliaTransform.transform(originalPoint);

            // Assert
            assertNotEquals(0, transformedPoint.getX0(), "The X component should not incorrectly be 0.");
            assertNotEquals(0, transformedPoint.getX1(), "The Y component should not incorrectly be 0.");


        }
    }

