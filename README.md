# Software Testing Homework 2

A Java-based JUnit 5 project for unit testing core classes in a small domain model (`Calculator`, `Product`, `Recipe`, `RecipeBook`, `UserService`).

## Highlights

- JUnit 5 test suite with focused unit tests per class
- Parameterized tests for broader input coverage
- Exception-path validation (`assertThrows`)
- Coverage-friendly test organization

## Project Structure

```text
src/
  main/najah/code/   -> Production classes
  main/najah/test/   -> JUnit 5 tests + AllTestsSuite
bin/                 -> Compiled output
```

## Tech Stack

- Java 21
- JUnit Jupiter 5.10.2
- JUnit Platform 1.10.2
- IntelliJ IDEA / Eclipse compatible layout

## Running Tests (IntelliJ IDEA)

1. Open the project.
2. Ensure the SDK is set to Java 21.
3. Run `AllTestsSuite` from:
   - `src/main/najah/test/AllTestsSuite.java`

## Running Coverage

1. Right-click `AllTestsSuite`.
2. Select **Run with Coverage**.
3. Review coverage in the IDE Coverage window.

Note: coverage is configured to focus on `main.najah.code.*` classes.

## Key Classes Under Test

- `Calculator`: arithmetic operations and edge cases
- `Product`: pricing and discount rules
- `Recipe`: recipe field parsing and validation
- `RecipeBook`: add/edit/delete recipe behavior
- `UserService`: email validation and authentication logic

## Repository

Remote: `https://github.com/islamyasin07/QA_Unit_Testing.git`
