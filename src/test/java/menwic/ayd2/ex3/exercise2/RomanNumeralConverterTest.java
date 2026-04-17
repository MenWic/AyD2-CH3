package menwic.ayd2.ex3.exercise2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RomanNumeralConverterTest {

    private final RomanNumeralConverter converter = new RomanNumeralConverter();

    @Test
    void shouldConvertRomanNumeralWithOnlyAdditions() {
        String romanNumeral = "MMVI";

        int result = converter.toInteger(romanNumeral);

        assertEquals(2006, result);
    }

    @Test
    void shouldConvertRomanNumeralWithAdditionsAndSubtractions() {
        String romanNumeral = "MCMXLIV";

        int result = converter.toInteger(romanNumeral);

        assertEquals(1944, result);
    }

    @Test
    void shouldConvertSingleSymbol() {
        String romanNumeral = "I";

        int result = converter.toInteger(romanNumeral);

        assertEquals(1, result);
    }

    @Test
    void shouldHandleLowercaseInput() {
        String romanNumeral = "mmvi";

        int result = converter.toInteger(romanNumeral);

        assertEquals(2006, result);
    }
}
