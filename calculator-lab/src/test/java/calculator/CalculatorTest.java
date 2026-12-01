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
    }

    // TODO: write your tests here
    @Test
    void subtrackTwoNumbers(){assertEquals(10., calculator.subtract(15., 5.), DELTA);}

    @Test
    void divideByZero(){
        ArithmeticException exception = assertThrows(ArithmeticException.class, () -> calculator.divide(10., 0));
        assertEquals("/ by zero", exception.getMessage());}

    @Test
    void divideTwoNumbers(){
        assertEquals(2., calculator.divide(10., 5.), DELTA);
    }
    @ParameterizedTest
    @CsvSource({"10.,5.", "25.,2.", "5.,10."})
    void multiplyTwoNumbers(double num1, double num2){
       assertEquals(50., calculator.multiply(num1, num2), DELTA);
    }

    @Test
    void powerOfTwoNumbers() {assertEquals(4., calculator.power(2.,2), DELTA);}

    @Test
    void squareRootOfTwoNumbers() {assertEquals(4.,calculator.sqrt(16.), DELTA);}

    @Test
    void factoriaOfNumber(){assertEquals(24.,calculator.factorial(4), DELTA);}
}
