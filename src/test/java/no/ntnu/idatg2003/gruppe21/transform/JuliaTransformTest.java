package no.ntnu.idatg2003.gruppe21.transform;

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
