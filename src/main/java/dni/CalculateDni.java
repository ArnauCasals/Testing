package dni;

public class CalculateDni {

    public char calculateLetter(int number) {

        String letters = "TRWAGMYFPDXBNJZSQVHLCKE";

        return letters.charAt(number % 23);
    }
}