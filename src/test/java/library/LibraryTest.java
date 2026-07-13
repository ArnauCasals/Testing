package library;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LibraryTest {

    @Test
    void shouldCreateANonNullBookCollection() {

        Library library = new Library();

        assertThat(library.getBooks()).isNotNull();
    }

    @Test
    void shouldIncreaseCollectionSizeWhenBooksAreAdded() {

        Library library = new Library();

        library.addBook("Harry Potter");
        library.addBook("The Hobbit");
        library.addBook("1984");

        assertThat(library.getBooks()).hasSize(3);
    }
    @Test
    void shouldKeepInsertionOrderWhenAddingBooks() {

        Library library = new Library();

        library.addBook("Harry Potter");
        library.addBook("The Hobbit");
        library.addBook("1984");

        assertThat(library.getBooks())
                .containsExactly(
                        "Harry Potter",
                        "The Hobbit",
                        "1984");
    }
    @Test
    void shouldReturnBookTitleByPosition() {

        Library library = new Library();

        library.addBook("Harry Potter");
        library.addBook("The Hobbit");

        assertThat(library.getBook(1)).isEqualTo("The Hobbit");
    }
    @Test
    void shouldAddBookAtSpecificPosition() {

        Library library = new Library();

        library.addBook("Harry Potter");
        library.addBook("1984");

        library.addBook(1, "The Hobbit");

        assertThat(library.getBooks())
                .containsExactly(
                        "Harry Potter",
                        "The Hobbit",
                        "1984");
    }
    @Test
    void shouldRemoveBookByTitle() {

        Library library = new Library();

        library.addBook("Harry Potter");
        library.addBook("The Hobbit");
        library.addBook("1984");

        library.removeBook("The Hobbit");

        assertThat(library.getBooks())
                .containsExactly(
                        "Harry Potter",
                        "1984");
    }
    @Test
    void shouldReturnSortedBookListWithoutModifyingOriginal() {

        Library library = new Library();

        library.addBook("The Hobbit");
        library.addBook("Harry Potter");
        library.addBook("1984");

        assertThat(library.getSortedBooks())
                .containsExactly(
                        "1984",
                        "Harry Potter",
                        "The Hobbit");

        assertThat(library.getBooks())
                .containsExactly(
                        "The Hobbit",
                        "Harry Potter",
                        "1984");
    }
    @Test
    void shouldNotAllowDuplicateBookTitles() {

        Library library = new Library();

        library.addBook("Harry Potter");
        library.addBook("Harry Potter");

        assertThat(library.getBooks()).hasSize(1);
    }
    @Test
    void shouldNotAllowDuplicateBookTitlesWhenAddingAtPosition() {

        Library library = new Library();

        library.addBook("Harry Potter");
        library.addBook(0, "Harry Potter");

        assertThat(library.getBooks())
                .containsExactly("Harry Potter");
    }
    @Test
    void shouldThrowExceptionWhenGettingBookWithNegativePosition() {

        Library library = new Library();

        assertThrows(IndexOutOfBoundsException.class,
                () -> library.getBook(-1));
    }
    @Test
    void shouldThrowExceptionWhenGettingBookWithPositionOutOfBounds() {

        Library library = new Library();

        library.addBook("Harry Potter");

        assertThrows(IndexOutOfBoundsException.class,
                () -> library.getBook(5));
    }
    @Test
    void shouldThrowExceptionWhenAddingBookAtNegativePosition() {

        Library library = new Library();

        assertThrows(IndexOutOfBoundsException.class,
                () -> library.addBook(-1, "Harry Potter"));
    }
    @Test
    void shouldThrowExceptionWhenAddingBookAtPositionOutOfBounds() {

        Library library = new Library();

        assertThrows(IndexOutOfBoundsException.class,
                () -> library.addBook(3, "Harry Potter"));
    }
    @Test
    void shouldThrowExceptionWhenBookTitleIsNull() {

        Library library = new Library();

        assertThrows(IllegalArgumentException.class,
                () -> library.addBook(null));
    }
    @Test
    void shouldThrowExceptionWhenBookTitleIsEmpty() {

        Library library = new Library();

        assertThrows(IllegalArgumentException.class,
                () -> library.addBook(""));
    }
    @Test
    void shouldThrowExceptionWhenBookTitleContainsOnlySpaces() {

        Library library = new Library();

        assertThrows(IllegalArgumentException.class,
                () -> library.addBook("   "));
    }
}