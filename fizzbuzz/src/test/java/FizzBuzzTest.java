import org.example.FizzBuzz;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class FizzBuzzTest {

    @DisplayName("taghsim 3 ")
    @Test
    @Order(1)
    void test1() {

        String expected = "Fizz ";

        assertEquals(expected, FizzBuzz.tabe(3), "Should return Fizz");
    }

    @DisplayName("taghsim 5")
    @Test
    @Order(2)
    void test2() {

        String expected = "Buzz";

        assertEquals(expected, FizzBuzz.tabe(5), "Should return Buzz");
    }

    @DisplayName("taghsim 3 and 5")
    @Test
    @Order(3)
    void test3() {

        String expected = "FizzBuzz";

        assertEquals(expected, FizzBuzz.tabe(15), "Should return FizzBuzz");
    }

    @DisplayName("mosavi 1 bashe")
    @Test
    @Order(4)
    void test4() {

        String expected = "1";

        assertEquals(expected, FizzBuzz.tabe(1), "Should return 1");
    }

    @DisplayName("Test Small data file")
    @ParameterizedTest(name="value={0}, expected={1}")
    @CsvFileSource(resources="/small-test-data.csv")
    @Order(5)
    void testSmallDataFile(int value, String expected) {

        assertEquals(expected, FizzBuzz.tabe(value));

    }

    @DisplayName("Test Medium data file")
    @ParameterizedTest(name="value={0}, expected={1}")
    @CsvFileSource(resources="/medium-test-data.csv")
    @Order(6)
    void test5(int value, String expected) {

        assertEquals(expected, FizzBuzz.tabe(value));

    }

    @DisplayName("Test Large data file")
    @ParameterizedTest(name="value={0}, expected={1}")
    @CsvFileSource(resources="/large-test-data.csv")
    @Order(7)
    void test6(int value, String expected) {

        assertEquals(expected, FizzBuzz.tabe(value));

    }

}
