package dni;

public class CalculateDni {

    public char calculateLetter(int number) {

        if (number < 0 || number > 99999999) {
            throw new IllegalArgumentException("Invalid DNI number");
        }

        String letters = "TRWAGMYFPDXBNJZSQVHLCKE";

        return letters.charAt(number % 23);
    }
}