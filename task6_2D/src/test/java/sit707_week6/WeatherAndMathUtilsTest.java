package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class WeatherAndMathUtilsTest {

    // Student Information Tests
    @Test
    public void testStudentIdentity() {
        String studentId = "225147574";
        Assert.assertNotNull("Student ID should not be null", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Manav";
        Assert.assertNotNull("Student name should not be null", studentName);
    }

    // Weather Advice Tests (Right-BICEP Principles)

    // Right - Correctness of valid inputs
    @Test
    public void testAllClear() {
        Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(10.0, 2.0));
    }

    // Boundary - Check edge cases for wind and rain
    @Test
    public void testBoundaryWindAndRain() {
        Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(0.0, 0.0));
        Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(70.1, 0.0));
        Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(0.0, 6.1));
    }

    // Error Conditions - Invalid negative inputs
    @Test
    public void testInvalidWeatherInputs() {
        Assert.assertEquals("INVALID INPUT", WeatherAndMathUtils.weatherAdvice(-5.0, 0.0));
        Assert.assertEquals("INVALID INPUT", WeatherAndMathUtils.weatherAdvice(0.0, -2.0));
        Assert.assertEquals("INVALID INPUT", WeatherAndMathUtils.weatherAdvice(-5.0, -2.0));
    }

    // Cross-check - Validate correctness using multiple methods
    @Test
    public void testCancelDueToHighWind() {
        Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(80.0, 0.0));
    }

    @Test
    public void testCancelDueToHighRain() {
        Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(0.0, 6.5));
    }

    @Test
    public void testWarnDueToModerateWind() {
        Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(50.0, 0.0));
    }

    @Test
    public void testWarnDueToModerateRain() {
        Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(0.0, 4.5));
    }

    // Inverse - Test opposite conditions
    @Test
    public void testOppositeWeatherConditions() {
        Assert.assertNotEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(20.0, 1.0));
        Assert.assertNotEquals("WARN", WeatherAndMathUtils.weatherAdvice(10.0, 1.0));
    }

    // Math Function Tests (Right-BICEP Principles)

    // Right - Correct detection of even numbers
    @Test
    public void testNumberIsEven() {
        Assert.assertTrue("Number should be even", WeatherAndMathUtils.isEven(4));
    }

    // Inverse - Detecting odd numbers as not even
    @Test
    public void testNumberIsOdd() {
        Assert.assertFalse("Number should not be even", WeatherAndMathUtils.isEven(3));
    }

    // Boundary - Edge case checks for zero and negative numbers
    @Test
    public void testEvenWithZeroAndNegative() {
        Assert.assertTrue("Zero should be even", WeatherAndMathUtils.isEven(0));
        Assert.assertFalse("Negative number should not be even", WeatherAndMathUtils.isEven(-3));
    }

    // Prime Number Tests (Right-BICEP Principles)

    // Right - Correctly identify prime numbers
    @Test
    public void testPrimeNumber() {
        Assert.assertTrue("7 should be prime", WeatherAndMathUtils.isPrime(7));
        Assert.assertTrue("97 should be prime", WeatherAndMathUtils.isPrime(97));
    }

    // Inverse - Non-prime numbers detection
    @Test
    public void testNonPrimeNumber() {
        Assert.assertFalse("4 should not be prime", WeatherAndMathUtils.isPrime(4));
        Assert.assertFalse("1 should not be prime", WeatherAndMathUtils.isPrime(1));
        Assert.assertFalse("0 should not be prime", WeatherAndMathUtils.isPrime(0));
    }

    // Boundary - Edge case tests for negative and zero values
    @Test
    public void testPrimeWithEdgeCases() {
        Assert.assertFalse("Negative number should not be prime", WeatherAndMathUtils.isPrime(-7));
        Assert.assertFalse("Zero should not be prime", WeatherAndMathUtils.isPrime(0));
    }

    // Performance - Test with large prime number
    @Test
    public void testLargePrimeNumber() {
        Assert.assertTrue("97 should be prime", WeatherAndMathUtils.isPrime(97));
    }

    // Cross-check - Validate prime calculation using known primes
    @Test
    public void testCrossCheckPrime() {
        Assert.assertTrue("13 should be prime", WeatherAndMathUtils.isPrime(13));
        Assert.assertFalse("9 should not be prime", WeatherAndMathUtils.isPrime(9));
    }
    
    // Cross-check - Validate prime calculation using known prime sequences
    @Test
    public void testCrossCheckPrimeSequence() {
        int[] knownPrimes = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};
        for (int prime : knownPrimes) {
            Assert.assertTrue(prime + " should be prime", WeatherAndMathUtils.isPrime(prime));
        }
    }
 // Performance - Test with very large prime numbers
    @Test
    public void testVeryLargePrimeNumber() {
        Assert.assertTrue("Large prime should be prime", WeatherAndMathUtils.isPrime(2147483647)); // Largest 32-bit prime
    }

}