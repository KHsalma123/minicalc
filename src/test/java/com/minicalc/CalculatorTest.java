package com.minicalc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@DisplayName("Tests de la classe Calculator")
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // ---------- Addition ----------

    @Test
    @DisplayName("Addition de deux nombres positifs")
    void add_shouldReturnSum() {
        assertEquals(5.0, calculator.add(2, 3), DELTA);
    }

    @ParameterizedTest(name = "{0} + {1} = {2}")
    @CsvSource({
        "0, 0, 0",
        "-2, 3, 1",
        "-2, -3, -5",
        "1.5, 2.5, 4.0"
    })
    @DisplayName("Addition : cas variés")
    void add_shouldHandleVariousCases(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    // ---------- Soustraction ----------

    @Test
    @DisplayName("Soustraction de deux nombres positifs")
    void subtract_shouldReturnDifference() {
        assertEquals(2.0, calculator.subtract(5, 3), DELTA);
    }

    @Test
    @DisplayName("Soustraction avec résultat négatif")
    void subtract_shouldReturnNegativeResult() {
        assertEquals(-2.0, calculator.subtract(3, 5), DELTA);
    }

    // ---------- Multiplication ----------

    @Test
    @DisplayName("Multiplication de deux nombres positifs")
    void multiply_shouldReturnProduct() {
        assertEquals(12.0, calculator.multiply(3, 4), DELTA);
    }

    @Test
    @DisplayName("Multiplication par zéro")
    void multiply_byZero_shouldReturnZero() {
        assertEquals(0.0, calculator.multiply(7, 0), DELTA);
    }

    @Test
    @DisplayName("Multiplication avec un nombre négatif")
    void multiply_withNegative_shouldReturnNegative() {
        assertEquals(-12.0, calculator.multiply(-3, 4), DELTA);
    }

    // ---------- Division ----------

    // Branche "b != 0" de la condition
    @Test
    @DisplayName("Division normale (branche diviseur non nul)")
    void divide_shouldReturnQuotient() {
        assertEquals(2.5, calculator.divide(5, 2), DELTA);
    }

    @Test
    @DisplayName("Division d'un nombre négatif")
    void divide_negativeNumber_shouldReturnNegativeQuotient() {
        assertEquals(-4.0, calculator.divide(-8, 2), DELTA);
    }

    @Test
    @DisplayName("Division de zéro par un nombre non nul")
    void divide_zeroByNonZero_shouldReturnZero() {
        assertEquals(0.0, calculator.divide(0, 5), DELTA);
    }

    // Branche "b == 0" de la condition
    @Test
    @DisplayName("Division par zéro (branche diviseur nul) : exception levée")
    void divide_byZero_shouldThrowArithmeticException() {
        ArithmeticException exception =
                assertThrows(ArithmeticException.class, () -> calculator.divide(10, 0));

        assertEquals("Division par zéro impossible", exception.getMessage());
    }
}
