package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Your tests for the Calculator class.
 * <p>
 * Write at least one test for every rule in the specification (the JavaDoc in Calculator.java).
 * Above every test, write a short comment explaining WHY you test this case.
 */
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // Example "happy path" test: adding two positive numbers.
    @Test
    void addReturnsSumOfTwoPositiveNumbers() {

        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
        assertEquals(-5.0, calculator.add(-2, -3), DELTA);
        assertEquals(3.0, calculator.add(-2, 5), DELTA);
        assertEquals(7.0, calculator.add(7, 0), DELTA);
        assertEquals(0.0, calculator.add(0, 0), DELTA);
        assertEquals(0.3, calculator.add(0.1, 0.2), DELTA);
        assertEquals(4.0, calculator.add(1.5, 2.5), DELTA);
    }

    // TODO: write your tests here
    @Test
    void subtrackTwoNumbers(){
        assertEquals(10., calculator.subtract(15., 5.), DELTA);
        assertEquals(2.0, calculator.subtract(5, 3), DELTA);
        assertEquals(-2.0, calculator.subtract(3, 5), DELTA);
        assertEquals(2.0, calculator.subtract(-3, -5), DELTA);
        assertEquals(-4.0, calculator.subtract(0, 4), DELTA);
        assertEquals(2.0, calculator.subtract(2.5, 0.5), DELTA);}

    @Test
    void divideByZero(){
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(10., 0));
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(5, 0));
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(0, 0));
    }

    @Test
    void divideTwoNumbers(){
        assertEquals(2., calculator.divide(10., 5.), DELTA);
        assertEquals(2., calculator.divide(10., 5.), DELTA);
        assertEquals(5.0, calculator.divide(10, 2), DELTA);
        assertEquals(3.5, calculator.divide(7, 2), DELTA);
        assertEquals(0.3333333333333333, calculator.divide(1, 3), DELTA);
        assertEquals(-3.0, calculator.divide(-9, 3), DELTA);
        assertEquals(2.0, calculator.divide(1, 0.5), DELTA);
        assertEquals(0.0, calculator.divide(0, 5), DELTA);
    }
    @ParameterizedTest
    @CsvSource({"10., 5., 50.",
            "25., 2., 50.",
            "5., 10., 50.",
            "3, 4, 12",
            "-3, 4, -12",
            "3, -4, -12",
            "-3, -4, 12",
            "5, 0, 0",
            "2.5, 4, 10",
            "0.5, 0.5, 0.25"})
    void multiplyTwoNumbers(double num1, double num2, double expected){
       assertEquals(expected, calculator.multiply(num1, num2), DELTA);
    }

    @Test
    void powerOfTwoNumbers() {
        assertEquals(4., calculator.power(2., 2), DELTA);
        assertEquals(1024.0, calculator.power(2, 10), DELTA);
        assertEquals(2.25, calculator.power(1.5, 2), DELTA);
        assertEquals(-8.0, calculator.power(-2, 3), DELTA);
        assertEquals(4.0, calculator.power(-2, 2), DELTA);
        assertEquals(0.0, calculator.power(0, 5), DELTA);
        assertEquals(1.0, calculator.power(5, 0), DELTA);
        assertEquals(1.0, calculator.power(-3, 0), DELTA);
        assertEquals(0.25, calculator.power(2, -2), DELTA);
        assertEquals(0.1, calculator.power(10, -1), DELTA);
        assertEquals(-0.5, calculator.power(-2, -1), DELTA);
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, -1));
    }

    @Test
    void squareRootOfTwoNumbers() {assertEquals(4., calculator.sqrt(16.), DELTA);
        assertEquals(1.4142135623730951, calculator.sqrt(2), DELTA);
        assertEquals(0.0, calculator.sqrt(0), DELTA);
        assertEquals(0.5, calculator.sqrt(0.25), DELTA);
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-4));}

    @Test
    void factoriaOfNumber(){assertEquals(24, calculator.factorial(4));
        assertEquals(1, calculator.factorial(0));
        assertEquals(1, calculator.factorial(1));
        assertEquals(120, calculator.factorial(5));
        assertEquals(3628800, calculator.factorial(10));
        assertEquals(2432902008176640000L, calculator.factorial(20));
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
        assertThrows(ArithmeticException.class, () -> calculator.factorial(21));
        assertThrows(ArithmeticException.class, () -> calculator.factorial(100));}
}
