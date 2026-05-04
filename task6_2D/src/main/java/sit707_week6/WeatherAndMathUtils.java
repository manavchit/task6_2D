package sit707_week6;

public class WeatherAndMathUtils {
	public static final double DANGEROUS_WINDSPEED = 70.0;
	public static final double DANGEROUS_RAINFALL = 6.0;
	public static final double CONCERNING_WINDSPEED = 45.0;
	public static final double CONCERNING_RAINFALL = 4.0;

	/**
	 * Advises weather alert based on wind-speed and precipitation.
	 * 
	 * 
	 * @param windSpeed
	 * @param precipitation
	 * @return
	 */
	public static String weatherAdvice(double windSpeed, double precipitation) {
	    // Check for invalid inputs
	    if (windSpeed < 0 || precipitation < 0) {
	        return "INVALID INPUT";
	    }

	    // Dangerous weather conditions
	    if (windSpeed > DANGEROUS_WINDSPEED || precipitation > DANGEROUS_RAINFALL ||
	        (windSpeed > CONCERNING_WINDSPEED && precipitation > CONCERNING_RAINFALL)) {
	        return "CANCEL";
	    }

	    // Concerning but not dangerous
	    if (windSpeed > CONCERNING_WINDSPEED || precipitation > CONCERNING_RAINFALL) {
	        return "WARN";
	    }

	    // Safe conditions
	    return "ALL CLEAR";
	}


	/**
	 * Calculates if a number is even.
	 * 
	 * @param a
	 * @return
	 */
	public static boolean isEven(int a) {
		if (a % 2 == 0) {
			return true;
		}
		return false;
	}

	/**
	 * Calculates if a number is prime.
	 * 
	 * @param n
	 * @return
	 */
	public static boolean isPrime(int n) {
	    // Negative numbers, 0, and 1 are not prime
	    if (n <= 1) {
	        return false;
	    }

	    // 2 is the only even prime number
	    if (n == 2) {
	        return true;
	    }

	    // Exclude even numbers greater than 2
	    if (n % 2 == 0) {
	        return false;
	    }

	    // Check for divisibility only up to the square root of n
	    for (int i = 3; i <= Math.sqrt(n); i += 2) {
	        if (n % i == 0) {
	            return false;
	        }
	    }

	    // If no divisors were found, the number is prime
	    return true;
	}

}