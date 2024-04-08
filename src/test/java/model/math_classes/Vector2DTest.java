package model.math_classes;

<<<<<<< HEAD
import no.ntnu.idatg2003.gruppe21.model.math_classes.Vector2D;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
//inspired by ChatGPT
class Vector2DTest {

    private Vector2D vectorA;
    private Vector2D vectorB;

    @BeforeEach
    void setUp() {
        // Opprett vektorer for testing
        vectorA = new Vector2D(1.0, 2.0);
        vectorB = new Vector2D(3.0, 4.0);
    }

    @Test
    void add_withValidVectors_shouldReturnCorrectSum() {
        Vector2D sum = vectorA.add(vectorB);
        assertEquals(4.0, sum.getX0(), "Summen av x0-komponentene er feil");
        assertEquals(6.0, sum.getX1(), "Summen av x1-komponentene er feil");
    }

    @Test
    void subtract_withValidVectors_shouldReturnCorrectDifference() {
        Vector2D difference = vectorA.subtract(vectorB);
        assertEquals(-2.0, difference.getX0(), "Differansen av x0-komponentene er feil");
        assertEquals(-2.0, difference.getX1(), "Differansen av x1-komponentene er feil");
    }

    @Test
    void getX0_onVector_shouldReturnCorrectX0Component() {
        assertEquals(1.0, vectorA.getX0(), "getX0 returnerte feil x0-komponent");
    }

    @Test
    void getX1_onVector_shouldReturnCorrectX1Component() {
        assertEquals(2.0, vectorA.getX1(), "getX1 returnerte feil x1-komponent");
    }

    @Test
    void add_withNullOtherVector_shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> vectorA.add(null),
                "add metoden skal kaste en IllegalArgumentException når den andre vektoren er null");
    }

    @Test
    void subtract_withNullOtherVector_shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> vectorA.subtract(null),
                "subtract metoden skal kaste en IllegalArgumentException når den andre vektoren er null");
    }

    @Test
    void constructVector_withNaNComponents_shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new Vector2D(Double.NaN, 1.0),
                "Konstruktøren skal kaste en IllegalArgumentException når en komponent er NaN");
        assertThrows(IllegalArgumentException.class, () -> new Vector2D(1.0, Double.NaN),
                "Konstruktøren skal kaste en IllegalArgumentException når en komponent er NaN");
    }

    // Her kan vi legge til flere tester for andre metoder og kanttilfeller
}
=======
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Vector2DTest {

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
    }

    @Test
    void add() {
        Vector2D v1 = new Vector2D(1, 2);
        Vector2D v2 = new Vector2D(3, 4);
        Vector2D v3 = v1.add(v2);
        assertEquals(4, v3.getX0());
        assertEquals(6, v3.getX1());
    }

    @Test
    void subtract() {
        Vector2D v1 = new Vector2D(1, 2);
        Vector2D v2 = new Vector2D(3, 4);
        Vector2D v3 = v1.subtract(v2);
        assertEquals(-2, v3.getX0());
        assertEquals(-2, v3.getX1());
    }
}





>>>>>>> New_Changes
