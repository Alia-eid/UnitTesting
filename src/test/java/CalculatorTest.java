import org.example.Calculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/*
  Unit tests for the Calculator class.
  Each test verifies the correctness of the add method under different conditions.
 */
public class CalculatorTest {

    private Calculator calculator;

    /*
      This method runs before each test case.
      It initializes a new Calculator object to ensure tests are independent.
     */
    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    /*
      Test Case 1: Adding two positive numbers.
      Expected: 2 + 3 = 5
      Reason: Checks the normal behavior of addition with positive integers.
     */
    @Test
    void testAddPositiveNumbers() {
        int result = calculator.add(2, 3);
        assertEquals(5, result, "2 + 3 should equal 5");
    }

    /*
      Test Case 2: Adding two negative numbers.
      Expected: -2 + -3 = -5
      Reason: Ensures the method correctly handles negative integers.
     */
    @Test
    void testAddNegativeNumbers() {
        int result = calculator.add(-2, -3);
        assertEquals(-5, result, "-2 + -3 should equal -5");
    }

    /*
      Test Case 3: Adding a positive and a negative number.
      Expected: -2 + 3 = 1
      Reason: Validates the method handles mixed signs correctly.
     */
    @Test
    void testAddPositiveAndNegative() {
        int result = calculator.add(-2, 3);
        assertEquals(1, result, "-2 + 3 should equal 1");
    }

    /*
      Test Case 4: Adding zero to another number.
      Expected: 0 + 5 = 5
      Reason: Verifies that adding zero does not change the value.
      Also checks with assertTrue that the result is positive.
     */
    @Test
    void testAddZero() {
        int result = calculator.add(0, 5);
        assertEquals(5, result, "0 + 5 should equal 5");
        assertTrue(result > 0, "Result should be positive");
    }
}
