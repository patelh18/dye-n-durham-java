package namesorter;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/** Orders names by last name, then by each given name in turn. */
public final class NameSorter {

    private static final Comparator<String> ALPHABETICAL = String.CASE_INSENSITIVE_ORDER;

    private static final Comparator<Name> BY_LAST_NAME_THEN_GIVEN_NAMES =
            Comparator.comparing(Name::lastName, ALPHABETICAL)
                    .thenComparing(Name::givenNames, NameSorter::compareGivenNames);

    public List<Name> sort(List<Name> names) {
        return names.stream().sorted(BY_LAST_NAME_THEN_GIVEN_NAMES).toList();
    }

    /**
     * Compares given names the way a dictionary compares words: left to right, and if one list is
     * a prefix of the other the shorter one comes first, so "Ada" precedes "Ada Bea".
     */
    private static int compareGivenNames(List<String> left, List<String> right) {
        return Arrays.compare(
                left.toArray(String[]::new),
                right.toArray(String[]::new),
                ALPHABETICAL);
    }
}
