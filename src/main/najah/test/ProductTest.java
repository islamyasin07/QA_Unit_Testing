package main.najah.test;

import main.najah.code.Product;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;


@DisplayName("Product Tests")
public class ProductTest {

	Product product;

	@BeforeEach
	void setUp() {
		product = new Product("Laptop", 1000);
		System.out.println("Setup Product");
	}

	@AfterEach
	void tearDown() {
		System.out.println("Finished Product Test");
	}

	// ================= CONSTRUCTOR =================

	@Test
	@DisplayName("Valid product creation")
	void testValidConstructor() {
		Product p = new Product("Phone", 500);
		assertEquals("Phone", p.getName());
		assertEquals(500, p.getPrice());
	}

	@Test
	@DisplayName("Constructor with negative price throws exception")
	void testInvalidConstructor() {
		assertThrows(IllegalArgumentException.class, () -> new Product("BadProduct", -100));
	}

	// ================= DISCOUNT =================

	@Test
	@DisplayName("Apply valid discount")
	void testApplyValidDiscount() {
		product.applyDiscount(20);
		assertEquals(20, product.getDiscount());
		assertTrue(product.getDiscount() <= 50);
	}

	@Test
	@DisplayName("Apply invalid discount (negative)")
	void testApplyNegativeDiscount() {
		assertThrows(IllegalArgumentException.class, () -> product.applyDiscount(-10));
	}

	@Test
	@DisplayName("Apply invalid discount (greater than 50)")
	void testApplyTooHighDiscount() {
		assertThrows(IllegalArgumentException.class, () -> product.applyDiscount(60));
	}

	// ================= FINAL PRICE =================

	@Test
	@DisplayName("Final price calculation with discount")
	void testFinalPriceWithDiscount() {
		product.applyDiscount(10);
		double finalPrice = product.getFinalPrice();

		assertEquals(900, finalPrice);
		assertNotEquals(1000, finalPrice);
	}

	@Test
	@DisplayName("Final price without discount")
	void testFinalPriceNoDiscount() {
		double finalPrice = product.getFinalPrice();

		assertEquals(1000, finalPrice);
		assertTrue(finalPrice > 0);
	}

	// ================= PARAMETERIZED =================

	@ParameterizedTest
	@DisplayName("Parameterized discount test")
	@CsvSource({
			"10,900",
			"20,800",
			"50,500"
	})
	void testParameterizedDiscount(double discount, double expectedPrice) {
		product.applyDiscount(discount);
		assertEquals(expectedPrice, product.getFinalPrice());
	}
}