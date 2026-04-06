package main.najah.test;

import main.najah.code.Recipe;
import main.najah.code.RecipeException;
import org.junit.jupiter.api.*;
import java.lang.reflect.Field;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Recipe Tests")
public class RecipeTest {

    Recipe recipe;

    @BeforeEach
    void setUp() {
        recipe = new Recipe();
        System.out.println("Setup Recipe");
    }

    @AfterEach
    void tearDown() {
        System.out.println("Finished Recipe Test");
    }

    // ================= NAME =================

    @Test
    @DisplayName("Set and get name")
    void testName() {
        recipe.setName("Espresso");
        assertEquals("Espresso", recipe.getName());
    }

    // ================= PRICE =================

    @Test
    @DisplayName("Set valid price")
    void testValidPrice() throws RecipeException {
        recipe.setPrice("10");
        assertEquals(10, recipe.getPrice());
    }

    @Test
    @DisplayName("Set invalid price throws exception")
    void testInvalidPrice() {
        assertThrows(RecipeException.class, () -> {
            recipe.setPrice("-5");
        });
    }

    // ================= COFFEE =================

    @Test
    void testValidCoffee() throws RecipeException {
        recipe.setAmtCoffee("5");
        assertEquals(5, recipe.getAmtCoffee());
    }

    @Test
    void testInvalidCoffee() {
        assertThrows(RecipeException.class, () -> {
            recipe.setAmtCoffee("-1");
        });
    }

    @Test
    void testInvalidCoffeeFormat() {
        assertThrows(RecipeException.class, () -> {
            recipe.setAmtCoffee("abc");
        });
    }

    // ================= MILK =================

    @Test
    void testValidMilk() throws RecipeException {
        recipe.setAmtMilk("3");
        assertEquals(3, recipe.getAmtMilk());
    }

    @Test
    void testInvalidMilk() {
        assertThrows(RecipeException.class, () -> {
            recipe.setAmtMilk("abc");
        });
    }

    @Test
    void testInvalidMilkNegative() {
        assertThrows(RecipeException.class, () -> {
            recipe.setAmtMilk("-1");
        });
    }

    // ================= SUGAR =================

    @Test
    void testValidSugar() throws RecipeException {
        recipe.setAmtSugar("2");
        assertEquals(2, recipe.getAmtSugar());
    }

    @Test
    void testInvalidSugar() {
        assertThrows(RecipeException.class, () -> {
            recipe.setAmtSugar("-3");
        });
    }

    @Test
    void testInvalidSugarFormat() {
        assertThrows(RecipeException.class, () -> {
            recipe.setAmtSugar("oops");
        });
    }

    // ================= CHOCOLATE =================

    @Test
    void testValidChocolate() throws RecipeException {
        recipe.setAmtChocolate("4");
        assertEquals(4, recipe.getAmtChocolate());
    }

    @Test
    void testInvalidChocolate() {
        assertThrows(RecipeException.class, () -> {
            recipe.setAmtChocolate("xyz");
        });
    }

    @Test
    void testInvalidChocolateNegative() {
        assertThrows(RecipeException.class, () -> {
            recipe.setAmtChocolate("-2");
        });
    }

    @Test
    @DisplayName("Set invalid non-numeric price throws exception")
    void testInvalidPriceFormat() {
        assertThrows(RecipeException.class, () -> {
            recipe.setPrice("ten");
        });
    }

    // ================= EQUALS =================

    @Test
    @DisplayName("Test equals method")
    void testEquals() {
        Recipe r1 = new Recipe();
        r1.setName("Coffee");

        Recipe r2 = new Recipe();
        r2.setName("Coffee");

        assertEquals(r1, r2);
    }

    @Test
    @DisplayName("Equals with same instance returns true")
    void testEqualsSameInstance() {
        assertEquals(recipe, recipe);
    }

    @Test
    @DisplayName("Equals with null returns false")
    void testEqualsNull() {
        assertNotEquals(null, recipe);
    }

    @Test
    @DisplayName("Equals with different type returns false")
    void testEqualsDifferentType() {
        assertNotEquals("Coffee", recipe);
    }

    @Test
    @DisplayName("Equals with different names returns false")
    void testEqualsDifferentNames() {
        Recipe r1 = new Recipe();
        r1.setName("Coffee");
        Recipe r2 = new Recipe();
        r2.setName("Tea");
        assertNotEquals(r1, r2);
    }

    @Test
    @DisplayName("Equals null name vs non-null name returns false")
    void testEqualsNullNameAgainstNonNull() {
        Recipe r1 = new Recipe(); // name defaults to ""
        r1.setName(null); // keep current value
        Recipe r2 = new Recipe();
        r2.setName("Coffee");
        assertNotEquals(r1, r2);
    }

    @Test
    @DisplayName("Hash code for equal recipes should match")
    void testHashCodeEqualRecipes() {
        Recipe r1 = new Recipe();
        r1.setName("Mocha");
        Recipe r2 = new Recipe();
        r2.setName("Mocha");
        assertEquals(r1.hashCode(), r2.hashCode());
    }

    @Test
    @DisplayName("Equals branch when internal names are null")
    void testEqualsWhenInternalNamesAreNull() throws Exception {
        Recipe r1 = new Recipe();
        Recipe r2 = new Recipe();
        r2.setName("Coffee");

        Field nameField = Recipe.class.getDeclaredField("name");
        nameField.setAccessible(true);
        nameField.set(r1, null);

        assertNotEquals(r1, r2);

        nameField.set(r2, null);
        assertEquals(r1, r2);
    }

    // ================= toString =================

    @Test
    @DisplayName("Test toString returns name")
    void testToString() {
        recipe.setName("Mocha");
        assertEquals("Mocha", recipe.toString());
    }
}
