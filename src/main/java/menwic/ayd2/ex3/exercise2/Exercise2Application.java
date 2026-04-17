package menwic.ayd2.ex3.exercise2;

public class Exercise2Application {

    public static void main(String[] args) {
        RomanNumeralConverter converter = new RomanNumeralConverter();
        String romanNumeral = args.length > 0 ? args[0] : "MMVI";
        System.out.println(converter.toInteger(romanNumeral));
    }
}
