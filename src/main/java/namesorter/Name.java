package namesorter;

import java.util.List;

/** A person's name: 1-3 given names followed by a last name. */
public record Name(List<String> givenNames, String lastName) {

    public static Name parse(String line) {
        throw new UnsupportedOperationException("not implemented");
    }
}
