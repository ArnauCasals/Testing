package library;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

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
}