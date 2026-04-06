package main.najah.test;

import main.najah.code.UserService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@Execution(ExecutionMode.CONCURRENT)
@DisplayName("UserService Tests")
class UserServiceTest {

	UserService userService = new UserService();

	@Test
	@DisplayName("Valid email should return true")
	void testValidEmail() {
		assertTrue(userService.isValidEmail("admin@test.com"));
		assertFalse(userService.isValidEmail("admintestcom"));
	}

	@Test
	@DisplayName("Null email should return false")
	void testNullEmail() {
		assertFalse(userService.isValidEmail(null));
		assertNotNull(userService);
	}

	@ParameterizedTest
	@CsvSource({
			"admin@test.com, true",
			"user@gmail.com, true",
			"invalidemail, false",
			"user@com, false",
			"test.com, false"
	})
	@DisplayName("Parameterized email validation test")
	void testIsValidEmailParameterized(String email, boolean expected) {
		assertEquals(expected, userService.isValidEmail(email));
	}

	@Test
	@DisplayName("Valid authentication should return true")
	void testAuthenticateValid() {
		assertTrue(userService.authenticate("admin", "1234"));
		assertFalse(userService.authenticate("admin", "wrong"));
	}

	@Test
	@DisplayName("Invalid authentication should return false")
	void testAuthenticateInvalid() {
		assertFalse(userService.authenticate("user", "1234"));
		assertFalse(userService.authenticate("wrong", "wrong"));
	}

	@Test
	@DisplayName("Authentication with null values should return false")
	void testAuthenticateWithNull() {
		assertFalse(userService.authenticate(null, null));
		assertFalse(userService.authenticate("admin", null));
	}

	@Test
	@Timeout(1)
	@DisplayName("UserService methods should execute quickly")
	void testTimeout() {
		userService.isValidEmail("fast@test.com");
		userService.authenticate("admin", "1234");
	}
}