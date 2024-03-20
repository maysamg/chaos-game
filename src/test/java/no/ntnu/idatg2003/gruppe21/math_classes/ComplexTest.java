package no.ntnu.idatg2003.gruppe21.math_classes;

import no.ntnu.idatg2003.gruppe21.math_classes.Complex;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ComplexTest {

    @Test
    void sqrt_shouldReturnCorrectResult_whenComplexNumberIsPositive() {
        Complex complex = new Complex(3, 4);
        Complex result = complex.sqrt();

        assertEquals(2, result.getRealPart(), 0.0001);
        assertEquals(1, result.getImaginaryPart(), 0.0001);
    }

    @Test
    void sqrt_shouldReturnCorrectResult_whenComplexNumberIsNegative() {
        Complex complex = new Complex(-3, -4);
        Complex result = complex.sqrt();

        assertEquals(0, result.getRealPart(), 0.0001);
        assertEquals(-2, result.getImaginaryPart(), 0.0001);
    }

    @Test
    void getRealPart_shouldReturnCorrectValue() {
        Complex complex = new Complex(3, 4);

        assertEquals(3, complex.getRealPart(), 0.0001);
    }

    @Test
    void getImaginaryPart_shouldReturnCorrectValue() {
        Complex complex = new Complex(3, 4);

        assertEquals(4, complex.getImaginaryPart(), 0.0001);
    }
}