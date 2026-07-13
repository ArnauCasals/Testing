package dni;

public class CalculateDni {

    private static final String DNI_LETTERS = "TRWAGMYFPDXBNJZSQVHLCKE";

    public char calculateLetter(int number) {

        if (number < 0 || number > 99999999) {
            throw new IllegalArgumentException("Invalid DNI number");
        }

        return DNI_LETTERS.charAt(number % 23);
    }
}