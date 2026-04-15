import java.util.ArrayList;
import java.util.List;

public class Library {

    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        if(book!= null) {
            books.add(book);
        }
        else {
            System.out.println("Can't add empty book");
        }
    }

    public boolean removeBook(Book book) {
        if (book == null) {
            System.out.println("Book can't be remove");
            return false;

        } else {
            return books.remove(book);

        }
    }
    public List<Book> getBooks() {
        return books;
    }

    public int getBookCount() {
        return books.size();
    }
}