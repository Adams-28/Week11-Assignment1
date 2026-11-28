package net.skillspire.library_system;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.Optional;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class LibraryServiceTest {

    private  final BookRepository repo = mock(BookRepository.class);

    private final LibraryService libraryService = new LibraryService(repo);


    // Testing valid book titles with CsvSource
    @ParameterizedTest
    @CsvSource({"Arthas, 3, true", "Arthas, 6, true", "Arthas, 7, false",
    "IT, 3, false", "'', 3, false", "'  ', 3, false", ", 3, false"})
    void bookTitleValidation(String title, int minlength, boolean expected) {

        boolean actual = libraryService.isBookTitleValid(title, minlength);

        assertEquals(expected, actual);
    }

    // Creating book data for Method Source testing
    static Stream<Arguments> bookValidation() {

        return Stream.of(
                Arguments.of(new Book("Arthas"), true),
                Arguments.of(new Book("IT"), false),
                Arguments.of(new Book(""), false),
                Arguments.of(new Book("Dune"), true),
                Arguments.of(new Book("Star Wars"), true),
                Arguments.of(new Book("War"), true),
                Arguments.of(new Book(" "), false),
                Arguments.of(new Book(null), false),
                Arguments.of(null, false)

        );
    }


    // Testing book validation with Method Source
    @ParameterizedTest
    @MethodSource("bookValidation")
    void bookValidationResult(
            Book book, boolean expected) {

        boolean actual = libraryService.isBookValid(book);

        assertEquals(expected, actual);
    }


    // Creating exception test for invalid book IDs
    @Test
    void getBookByIdThrowExceptionWhenNotFound() {

        Long id = 99L;

        when(repo.findById(id)).thenReturn(Optional.empty());

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> libraryService.getBookById(id));

        assertEquals("Book ID: 99 not found!",
        exception.getMessage());

    }


    // Creating exception test for invalid book titles
    @Test
    void validateBookTitleThrowExceptionIfInvalid() {

        Book book = new Book("IT");

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> libraryService.validateBook(book)
        );

        assertEquals("Book title must contain at least 3 characters!",
                exception.getMessage()
        );

        System.out.print(exception.getMessage());


    }

    // Method for ensuring an exception is not thrown for valid book objects
    @Test
    void validateBookWhenValidDoesNotThrowException() {

        Book book = new Book("Arthas");

        assertDoesNotThrow(() -> libraryService.isBookValid(book));
    }

    // Method to test valid books do not throw an exception when looked up by ID
    @Test
    void getBookByIDReturnBookIfExists() {

        Long id = 1L;
        Book book = new Book("Arthas");

        when(repo.findById(id)).thenReturn(Optional.of(book));

        Book result = assertDoesNotThrow(() -> libraryService.getBookById(id));

        assertEquals(book, result);

    }
}
