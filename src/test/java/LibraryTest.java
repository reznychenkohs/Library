import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

public class LibraryTest {

    private  Library library;

    private Book book1;

    private Book book2;

    @BeforeEach
    void setUp(){
        library = new Library();
        book1 = new Book("Harry Potter and the Philosopher's Stone", "J.K. Rowling");
        book2 = new Book("Winnie-the-Pooh", "A.A. Milne");
    }

    @Test
    void testAddBook(){
        library.addBook(book1);
        Assertions.assertEquals(1, library.getBookCount());
        Assertions.assertTrue(library.removeBook(book1));
    }

    @Test
    void testRemoveBook(){
        library.addBook(book1);
        library.removeBook(book1);
        Assertions.assertEquals(0, library.getBookCount());
    }

    @Test
    void  testAuthorNameAndTitle(){
        Assertions.assertEquals("Harry Potter and the Philosopher's Stone", book1.getTitle());
        Assertions.assertEquals("J.K. Rowling", book1.getAuthor());
    }

    @Test
    void  testGetBooks(){
        library.addBook(book1);
        library.addBook(book2);
        List<Book> books = library.getBooks();
        Assertions.assertEquals(2, books.size());
    }

    @Test
    void testBookSize(){
        library.addBook(book1);
        library.addBook(book2);
        Assertions.assertEquals(2,library.getBookCount());
    }

    @Test
    void testRemoveNotExistingBook(){
        Assertions.assertFalse(library.removeBook(book2));
    }

    @Test
    void testBoolEquality(){
        Book sameBook = new Book("Harry Potter and the Philosopher's Stone", "J.K. Rowling");
        Assertions.assertEquals(book1.hashCode(), sameBook.hashCode());
    }
}