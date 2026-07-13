package library;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Library {

    private List<String> books;

    public Library() {
        books = new ArrayList<>();
    }

    public List<String> getBooks() {
        return books;
    }

    public void addBook(String title) {
        if (!books.contains(title)) {
            books.add(title);
        }
    }
    public String getBook(int position) {
        return books.get(position);
    }
    public void addBook(int position, String title) {
        books.add(position, title);
    }
    public void removeBook(String title) {
        books.remove(title);
    }
    public List<String> getSortedBooks() {

        List<String> sortedBooks = new ArrayList<>(books);

        Collections.sort(sortedBooks);

        return sortedBooks;
    }
}