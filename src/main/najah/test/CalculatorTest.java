package main.najah.test;

import main.najah.code.Calculator;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Timeout;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Calculator Tests")
public class CalculatorTest {

	Calculator calc;

	@BeforeAll
	static void beforeAll() {
		System.out.println("== Starting Calculator Tests ==");
	}

	@AfterAll
	static void afterAll() {
		System.out.println("== Finished Calculator Tests ==");
	}

	@BeforeEach
	void setUp() {
		calc = new Calculator();
		System.out.println("Setup complete");
	}

	@AfterEach
	void tearDown() {
		System.out.println("Test finished");
	}

	// ================= ADD =================

	@Test
	@Order(1)
	@DisplayName("Test addition with multiple numbers")
	void testAddValid() {
		int result = calc.add(1, 2, 3);
		assertEquals(6, result);
		assertTrue(result > 0);
	}

	// ================= DIVIDE =================

	@Test
	@Order(2)
	@DisplayName("Test division valid case")
	void testDivideValid() {
		int result = calc.divide(10, 2);
		assertEquals(5, result);
		assertNotEquals(0, result);
	}

	@Test
	@Order(3)
	@DisplayName("Test division by zero throws exception")
	void testDivideByZero() {
		assertThrows(ArithmeticException.class, () -> {
			calc.divide(10, 0);
		});
	}

	// ================= FACTORIAL =================

	@Test
	@Order(4)
	@DisplayName("Test factorial valid input")
	void testFactorialValid() {
		int result = calc.factorial(5);
		assertEquals(120, result);
		assertTrue(result > 0);
	}

	@Test
	@Order(5)
	@DisplayName("Test factorial negative input throws exception")
	void testFactorialNegative() {
		assertThrows(IllegalArgumentException.class, () -> {
			calc.factorial(-1);
		});
	}

	// ================= PARAMETERIZED =================

	@ParameterizedTest
	@Order(6)
	@DisplayName("Parameterized addition test")
	@CsvSource({
			"1,2,3",
			"2,3,5",
			"5,5,10"
	})
	void testAddParameterized(int a, int b, int expected) {
		assertEquals(expected, calc.add(a, b));
	}

	// ================= TIMEOUT =================

	@Test
	@Order(7)
	@DisplayName("Test execution time for factorial")
	@Timeout(1)
	void testTimeout() {
		calc.factorial(10);
	}

	// ================= INTENTIONALLY FAILING =================

	@Test
	@Disabled("This test is intentionally wrong. Fix by correcting expected value.")
	@DisplayName("Failing test example")
	void failingTest() {
		assertEquals(999, calc.add(1, 2));
	}
}