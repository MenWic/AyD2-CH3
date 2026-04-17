package menwic.ayd2.ex3.exercise1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GreetingInterpolatorTest {

    private final GreetingInterpolator greetingInterpolator = new GreetingInterpolator();

    @Test
    void shouldReturnStandardGreetingWhenNameIsRegular() {
        String name = "Bob";

        String result = greetingInterpolator.greet(name);

        assertEquals("Hello, Bob.", result);
    }

    @Test
    void shouldReturnDefaultGreetingWhenNameIsNull() {
        String name = null;

        String result = greetingInterpolator.greet(name);

        assertEquals("Hello, my friend.", result);
    }

    @Test
    void shouldReturnDefaultGreetingWhenNameIsBlank() {
        String name = "   ";

        String result = greetingInterpolator.greet(name);

        assertEquals("Hello, my friend.", result);
    }

    @Test
    void shouldReturnShoutingGreetingWhenNameIsUppercase() {
        String name = "JERRY";

        String result = greetingInterpolator.greet(name);

        assertEquals("HELLO JERRY!", result);
    }
}
