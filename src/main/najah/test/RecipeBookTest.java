package main.najah.test;

import main.najah.code.Recipe;
import main.najah.code.RecipeBook;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("RecipeBook Tests")
public class RecipeBookTest {

    RecipeBook book;
    Recipe recipe1;
    Recipe recipe2;

    @BeforeEach
    void setUp() {
        book = new RecipeBook();

        recipe1 = new Recipe();
        recipe1.setName("Coffee");

        recipe2 = new Recipe();
        recipe2.setName("Tea");

        System.out.println("Setup RecipeBook");
    }

    @AfterEach
    void tearDown() {
        System.out.println("Finished RecipeBook Test");
    }

    // ================= ADD =================

    @Test
    @DisplayName("Add recipe successfully")
    void testAddRecipeSuccess() {
        assertTrue(book.addRecipe(recipe1));
        assertEquals(recipe1, book.getRecipes()[0]);
    }

    @Test
    @DisplayName("Add duplicate recipe should fail")
    void testAddDuplicateRecipe() {
        book.addRecipe(recipe1);
        assertFalse(book.addRecipe(recipe1));
    }

    @Test
    @DisplayName("Add recipe when full should fail")
    void testAddRecipeWhenFull() {
        for (int i = 0; i < 4; i++) {
            Recipe r = new Recipe();
            r.setName("R" + i);
            book.addRecipe(r);
        }

        Recipe extra = new Recipe();
        extra.setName("Extra");

        assertFalse(book.addRecipe(extra));
    }

    // ================= DELETE =================

    @Test
    @DisplayName("Delete existing recipe")
    void testDeleteRecipeSuccess() {
        book.addRecipe(recipe1);
        String deleted = book.deleteRecipe(0);

        assertEquals("Coffee", deleted);
        assertNotNull(book.getRecipes()[0]); // replaced with empty recipe
    }

    @Test
    @DisplayName("Delete non-existing recipe returns null")
    void testDeleteRecipeNull() {
        assertNull(book.deleteRecipe(0));
    }

    // ================= EDIT =================

    @Test
    @DisplayName("Edit existing recipe")
    void testEditRecipeSuccess() {
        book.addRecipe(recipe1);

        Recipe newRecipe = new Recipe();
        newRecipe.setName("Latte");

        String oldName = book.editRecipe(0, newRecipe);

        assertEquals("Coffee", oldName);
        assertEquals("", book.getRecipes()[0].getName()); // name cleared in method
    }

    @Test
    @DisplayName("Edit non-existing recipe returns null")
    void testEditRecipeNull() {
        Recipe newRecipe = new Recipe();
        newRecipe.setName("Latte");

        assertNull(book.editRecipe(0, newRecipe));
    }

    // ================= GET =================

    @Test
    @DisplayName("Get recipes array")
    void testGetRecipes() {
        Recipe[] recipes = book.getRecipes();

        assertNotNull(recipes);
        assertEquals(4, recipes.length);
    }
}