package net.skillspire.library_system;


import org.springframework.stereotype.Service;

// Creating a service class to test AOP methods
@Service
public class LibraryService {

    private final BookRepository bookRepository;


    public LibraryService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }


    // Creating service method
    public Book getBookById(Long id) {

        return bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book ID: " + id + " not found!"));


    }

    // Method for determining if a book title is valid
    public boolean isBookTitleValid(String title, int minLength) {

        if (title == null || title.isBlank()) {
            return false;
        }

        return title.length() >= minLength;
    }

    // Method for determining if the book object itself is valid
    public boolean isBookValid(Book book) {

        if (book == null) {
            return false;
        }

        return isBookTitleValid(book.getTitle(), 3);
    }

    // Creating an additional exception method
    public void validateBook(Book book) {

        if (!isBookValid(book)) {
            throw new IllegalArgumentException(
                    "Book title must contain at least 3 characters!"
            );
        }
    }
}
