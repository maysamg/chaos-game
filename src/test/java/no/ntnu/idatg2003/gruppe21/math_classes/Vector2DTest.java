package no.ntnu.idatg2003.gruppe21.math_classes;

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





