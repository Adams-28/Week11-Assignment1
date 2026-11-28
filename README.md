## Week 11 Assignment 1: Advanced Unit Testing Techniques in Spring (Library System)

## Parameterized Tests

#### @ValueSource

The `validateBookId()` method in the `ValidationAspect` class was tested using multiple valid and invalid book IDs.

- Valid IDs tested: `1`, `25`, and `100`
- Invalid IDs tested: `0`, `-1`, and `-100`

These values were selected to test and ensure that valid IDs were working and that invalid IDs were producing an exception.

#### @CsvSource

The `isBookTitleValid()` method in the `LibraryService` class was tested using different book titles, book title lengths, and verified with an expected result boolean.

Tests that were run:

- Valid book titles
- Titles that exactly meet the minimum length
- Titles below the minimum length
- Empty strings
- Whitespace-only strings
- Null titles

#### @MethodSource

The `isBookValid()` method was tested using Book objects created in `Stream<Arguments>`.

Test cases included valid books, books with invalid titles(not meeting the minimum length), books with null titles, and null Book objects.

`@MethodSource` was selected because it allows complex Java objects to be supplied directly to parameterized tests.

### Exception Testing

The `assertThrows()`  was used to verify that the following methods were correctly throwing an `IllegalArgumentException`:


-`getBookById()` Requested book does not exist

-`validateBook()` Book title does not meet validation requirements 

The exception messages were verified using `assertEquals()` and `getMessage()`.

### Valid Input Testing

The `assertDoesNotThrow()` assertion was used to verify that:

- `validateBook()` accepts a valid Book object.
- `getBookById()` successfully retrieves an existing Book object.


### Running the Tests

Ran the following Maven command from the terminal in IntelliJ:

```powershell
.\mvnw.cmd clean test
```


### Test Results

<img width="1254" height="428" alt="TestingResults" src="https://github.com/user-attachments/assets/7f6d9a1e-37ef-428b-a11a-bfb3f70cd2b1" />
