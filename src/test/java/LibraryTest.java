import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryTest {

    private Library library;
    Book book1, book2;

    @BeforeEach
    void init(){
        library = new Library();
        book1 = new Book("Three Comrades", "Erich Maria Remarque");
        book2 = new Book("Harry Potter", "Joannne Rowling");
    }

    @Test
    void testAddBook(){
        library.addBook(book1);
        assertEquals(1, library.getBookCount());
        assertTrue(library.getBooks().contains(book1));
    }

    @Test
    void testAddBookException(){
        assertThrows(IllegalArgumentException.class, () -> library.addBook(null));
    }

    @Test
    void testRemoveBook(){
        library.addBook(book2);
        boolean result = library.removeBook(book2);
        assertTrue(result);
        assertEquals(0, library.getBookCount());
    }

    @Test
    void testRemoveBookWhenBookNotExists(){
        assertFalse(library.removeBook(book2));
    }

    @Test
    void testRemoveBookWhenBookIsNull(){
        assertFalse(library.removeBook(null));
    }

    @Test
    void testGetBooks(){
        library.addBook(book1);
        library.addBook(book2);
        assertEquals(2, library.getBookCount());
        assertTrue(library.getBooks().contains(book1));
        assertTrue(library.getBooks().contains(book2));
    }

    @Test
    void testGetBookCount(){
        library.addBook(book1);
        library.addBook(book2);
        assertEquals(2, library.getBookCount());
    }

    @Test
    void testGetBookCountForEmtyLibrary(){
        assertEquals(0, library.getBookCount());
    }

}
