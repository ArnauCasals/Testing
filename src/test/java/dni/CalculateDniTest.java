package dni;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculateDniTest {

    @ParameterizedTest
    @CsvSource({
            "12345678, Z",
            "11111111, H",
            "22222222, J",
            "33333333, P",
            "44444444, A",
            "55555555, K",
            "66666666, Q",
            "77777777, B",
            "88888888, Y",
            "99999999, R"
    })

    void shouldReturnCorrectDniLetter(int number, char expectedLetter) {
        CalculateDni calculateDni = new CalculateDni();

        assertThat(calculateDni.calculateLetter(number))
                .isEqualTo(expectedLetter);

    }
    @Test
    void shouldThrowExceptionWhenDniIsNegative() {

        CalculateDni calculateDni = new CalculateDni();

        assertThrows(IllegalArgumentException.class, () -> {
            calculateDni.calculateLetter(-1);
        });
    }
    @Test
    void shouldThrowExceptionWhenDniIsTooLarge() {

        CalculateDni calculateDni = new CalculateDni();

        assertThrows(IllegalArgumentException.class, () -> {
            calculateDni.calculateLetter(100000000);
        });
    }
}