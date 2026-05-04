import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SI2026Lab2Test {

    // ---------------------------------------------------------
    // Requirement 5: Every Statement Criterion (searchBookByTitle)
    // ---------------------------------------------------------
    @Test
    void searchBookEveryStatementTest() {
        Library library = new Library();
        library.addBook(new Book("1984", "George Orwell", "Dystopian"));

        // Test 1: Empty title
        assertThrows(IllegalArgumentException.class, () -> library.searchBookByTitle(""));

        // Test 2: Book not found
        assertNull(library.searchBookByTitle("The Hobbit"));

        // Test 3: Book found
        assertNotNull(library.searchBookByTitle("1984"));
        assertEquals(1, library.searchBookByTitle("1984").size());
    }

    // ---------------------------------------------------------
    // Requirement 7: Every Branch Criterion (borrowBook)
    // ---------------------------------------------------------
    @Test
    void borrowBookEveryBranchTest() {
        Library library = new Library();
        Book book = new Book("1984", "George Orwell", "Dystopian");
        library.addBook(book);

        // Test 1: Empty title or author
        assertThrows(IllegalArgumentException.class, () -> library.borrowBook("", "George Orwell"));

        // Test 2: Book not found
        assertThrows(RuntimeException.class, () -> library.borrowBook("The Hobbit", "J.R.R. Tolkien"));

        // Test 3: Book found and successfully borrowed (!isBorrowed == true)
        assertDoesNotThrow(() -> library.borrowBook("1984", "George Orwell"));

        // Test 4: Book already borrowed (!isBorrowed == false)
        assertThrows(RuntimeException.class, () -> library.borrowBook("1984", "George Orwell"));
    }

    // ---------------------------------------------------------
    // Requirement 9: Multiple Condition Criterion
    // ---------------------------------------------------------
    @Test
    void borrowBookMultipleConditionTest() {
        Library library = new Library();
        library.addBook(new Book("1984", "George Orwell", "Dystopian"));

        // True || Any
        assertThrows(IllegalArgumentException.class, () -> library.borrowBook("", "George Orwell"));
        // False || True
        assertThrows(IllegalArgumentException.class, () -> library.borrowBook("1984", ""));
        // False || False
        assertDoesNotThrow(() -> library.borrowBook("1984", "George Orwell"));
    }

    @Test
    void searchBookMultipleConditionTest() {
        Library library = new Library();
        library.addBook(new Book("1984", "George Orwell", "Dystopian"));

        // False && Any (Title doesn't match)
        assertNull(library.searchBookByTitle("The Hobbit"));

        // True && True (Title matches, not borrowed)
        assertNotNull(library.searchBookByTitle("1984"));

        // True && False (Title matches, IS borrowed)
        library.borrowBook("1984", "George Orwell");
        assertNull(library.searchBookByTitle("1984"));
    }
}