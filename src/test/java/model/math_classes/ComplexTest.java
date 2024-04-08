package model.math_classes;

<<<<<<< HEAD
import no.ntnu.idatg2003.gruppe21.model.math_classes.Complex;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
//inspired by ChatGPT
class ComplexTest {
    private Complex complex;

    @BeforeEach
    void setUp() {
        complex = new Complex(3.0, 4.0); // Oppretter et komplekst tall med en realdel og en imaginærdel
    }

    @Test
    void sqrt_shouldCalculateCorrectSquareRoot() {
        Complex sqrtComplex = complex.sqrt();
        double expectedReal = Math.sqrt((Math.sqrt(complex.getRealPart() * complex.getRealPart() + complex.getImaginaryPart() * complex.getImaginaryPart()) + complex.getRealPart()) / 2);
        double expectedImag = Math.signum(complex.getImaginaryPart()) * Math.sqrt((Math.sqrt(complex.getRealPart() * complex.getRealPart() + complex.getImaginaryPart() * complex.getImaginaryPart()) - complex.getRealPart()) / 2);
        assertEquals(expectedReal, sqrtComplex.getRealPart(), 0.0001, "Feil i beregningen av realdelen av kvadratroten.");
        assertEquals(expectedImag, sqrtComplex.getImaginaryPart(), 0.0001, "Feil i beregningen av imaginærdelen av kvadratroten.");
    }



    @Test
    void getRealPart_shouldReturnRealPart() {
        assertEquals(3.0, complex.getRealPart(), "Feil i henting av realdelen av det komplekse tallet.");
    }

    @Test
    void getImaginaryPart_shouldReturnImaginaryPart() {
        assertEquals(4.0, complex.getImaginaryPart(), "Feil i henting av imaginærdelen av det komplekse tallet.");
    }

    @Test
    void constructor_withNaNValues_shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> new Complex(Double.NaN, 1.0),
                "Konstruktøren skal kaste en IllegalArgumentException for NaN realdel.");
        assertThrows(IllegalArgumentException.class, () -> new Complex(1.0, Double.NaN),
                "Konstruktøren skal kaste en IllegalArgumentException for NaN imaginærdel.");
    }

    // Du kan legge til flere tester for å dekke over add og subtract metodene hvis nødvendig
    // Husk at disse metodene ville returnere Vector2D, så du må kaste dem til Complex for å teste
    // Ellers kan du overstyre disse metodene i Complex klassen for å returnere Complex objekter direkte
}
=======
import Complex;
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
>>>>>>> New_Changes
