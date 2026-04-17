package menwic.ayd2.ex3.exercise1;

import java.util.Locale;

public class GreetingInterpolator {

    public String greet(String name) {
        String normalizedName = normalizeName(name);
        if (normalizedName == null) {
            return "Hello, my friend.";
        }

        if (isShoutingName(normalizedName)) {
            return "HELLO " + normalizedName + "!";
        }

        return "Hello, " + normalizedName + ".";
    }

    private String normalizeName(String name) {
        if (name == null) {
            return null;
        }
        String trimmedName = name.trim();
        return trimmedName.isEmpty() ? null : trimmedName;
    }

    private boolean isShoutingName(String name) {
        boolean hasAtLeastOneLetter = name.chars().anyMatch(Character::isLetter);
        return hasAtLeastOneLetter && name.equals(name.toUpperCase(Locale.ROOT));
    }
}
