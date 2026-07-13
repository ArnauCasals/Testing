package library;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Library {

    private final List<String> books;

    public Library() {
        books = new ArrayList<>();
    }

    public List<String> getBooks() {
        return new ArrayList<>(books);
    }

    private boolean isDuplicate(String title) {
        return books.contains(title);
    }

    private boolean isValidTitle(String title) {
        return title != null && !title.trim().isEmpty();
    }

    public void addBook(String title) {

        if (!isValidTitle(title)) {
            throw new IllegalArgumentException("Invalid book title.");
        }

        if (!isDuplicate(title)) {
            books.add(title);
        }
    }

    public String getBook(int position) {
        return books.get(position);
    }

    public void addBook(int position, String title) {

        if (!isValidTitle(title)) {
            throw new IllegalArgumentException("Invalid book title.");
        }

        if (!isDuplicate(title)) {
            books.add(position, title);
        }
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