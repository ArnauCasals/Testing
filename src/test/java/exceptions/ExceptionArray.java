package exceptions;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class ExceptionArrayTest {

    @Test
    void shouldThrowArrayIndexOutOfBoundsException() {

        ExceptionArray exceptionArray = new ExceptionArray();

        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            exceptionArray.throwException();
        });
    }
}