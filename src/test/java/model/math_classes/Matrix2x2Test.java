package model.math_classes;

import no.ntnu.idatg2003.gruppe21.model.math_classes.Matrix2x2;
import no.ntnu.idatg2003.gruppe21.model.math_classes.Vector2D;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
//Inspired by ChatGPT
class Matrix2x2Test {

    @BeforeEach
    void setUp() {
        // Initialiser en matrise som kan gjenbrukes i flere tester
        Matrix2x2 matrix = new Matrix2x2(1, 2, 3, 4);
    }

    @AfterEach
    void tearDown() {
        // Rydde opp ressurser, om nødvendig. I dette tilfellet er det ingenting å rydde opp,
        // så denne kan forbli tom eller fjernes hvis det ikke er nødvendig.
    }

    @Test
    void constructMatrixWithValidValues_ShouldPass() {
        Matrix2x2 matrix = new Matrix2x2(1, 2, 3, 4);
        assertNotNull(matrix);
        assertEquals(1, matrix.getA00());
        assertEquals(2, matrix.getA01());
        assertEquals(3, matrix.getA10());
        assertEquals(4, matrix.getA11());
    }

    @Test
    void multiplyMatrixWithValidVector_ShouldReturnCorrectVector() {
        Matrix2x2 matrix = new Matrix2x2(1, 2, 3, 4);
        Vector2D vector = new Vector2D(5, 6);
        Vector2D result = matrix.multiply(vector);
        assertEquals(17, result.getX0());
        assertEquals(39, result.getX1());
    }

    @Test
    void constructMatrixWithNaN_ShouldThrowIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Matrix2x2(Double.NaN, 1, 2, 3);
        });
    }

    // Her kan du legge til flere tester for andre matriseoperasjoner som determinant, invers, addisjon, subtraksjon osv.
}