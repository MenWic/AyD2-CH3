package menwic.ayd2.ex3.exercise2;

import java.util.Locale;

public class RomanNumeralConverter {

    public int toInteger(String romanNumeral) {
        String normalizedValue = normalize(romanNumeral);

        int total = 0;
        for (int i = 0; i < normalizedValue.length(); i++) {
            int current = symbolValue(normalizedValue.charAt(i));
            int next = i + 1 < normalizedValue.length() ? symbolValue(normalizedValue.charAt(i + 1)) : 0;

            //Ahorita no se me ocurre otra forma de manejar la resta que no sea comparando el valor actual con el siguiente xD
            if (current < next) {
                total -= current;
            } else {
                total += current;
            }
        }

        return total;
    }


    private String normalize(String romanNumeral) {
        if (romanNumeral == null) {
            throw new IllegalArgumentException("Roman numeral cannot be null");
        }

        String normalized = romanNumeral.trim().toUpperCase(Locale.ROOT);
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("Roman numeral cannot be blank");
        }

        return normalized;
    }


    private int symbolValue(char symbol) {
        return switch (symbol) {
            case 'I' -> 1;
            case 'V' -> 5;
            case 'X' -> 10;
            case 'L' -> 50;
            case 'C' -> 100;
            case 'D' -> 500;
            case 'M' -> 1000;
            default -> throw new IllegalArgumentException("Invalid Roman numeral symbol: " + symbol);
        };
    }
}
