package namesorter;

import java.util.List;

/** A person's name: 1-3 given names followed by a last name. */
public record Name(List<String> givenNames, String lastName) {

    private static final int MAX_GIVEN_NAMES = 3;

    public Name {
        givenNames = List.copyOf(givenNames);
    }

    /**
     * Reads one name off a line, e.g. "Hunter Uriah Mathew Clarke".
     * The last token is the last name, everything before it is a given name.
     */
    public static Name parse(String line) {
        String[] tokens = line.trim().split("\\s+");
        int givenNameCount = tokens.length - 1;

        if (givenNameCount < 1 || givenNameCount > MAX_GIVEN_NAMES) {
            throw new IllegalArgumentException(
                    "a name needs a last name and 1 to 3 given names, got: \"" + line + "\"");
        }

        return new Name(List.of(tokens).subList(0, givenNameCount), tokens[givenNameCount]);
    }

    @Override
    public String toString() {
        return String.join(" ", givenNames) + " " + lastName;
    }
}
