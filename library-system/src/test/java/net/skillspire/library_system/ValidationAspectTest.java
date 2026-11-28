package net.skillspire.library_system;


import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ValidationAspectTest {

    private final ValidationAspect validationAspect = new ValidationAspect();

    // Testing the validation of multiple book IDs using ValueSource
    @ParameterizedTest
    @ValueSource(longs = {1L, 25L, 100L})
    void validBookIdTest(long id) {

        assertDoesNotThrow(() -> validationAspect.validateBookId(id));
    }


    // Testing invalid book IDs and throwing an exception
    @ParameterizedTest
    @ValueSource(longs = {0L, -1L, -100L})
    void invalidBookIdTest(long id) {

        IllegalArgumentException exception =
                assertThrows(IllegalArgumentException.class,
                        () -> validationAspect.validateBookId(id));

        System.out.println(exception.getMessage());
    }
}
