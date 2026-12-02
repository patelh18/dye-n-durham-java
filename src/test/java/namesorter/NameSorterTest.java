package namesorter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class NameSorterTest {

    private final NameSorter sorter = new NameSorter();

    @Test
    void sorts_the_example_from_the_brief() {
        List<String> sorted = sort(
                "Janet Parsons",
                "Vaughn Lewis",
                "Adonis Julius Archer",
                "Shelby Nathan Yoder",
                "Marin Alvarez",
                "London Lindsey",
                "Beau Tristan Bentley",
                "Leo Gardner",
                "Hunter Uriah Mathew Clarke",
                "Mikayla Lopez",
                "Frankie Conner Ritter");

        assertEquals(
                List.of(
                        "Marin Alvarez",
                        "Adonis Julius Archer",
                        "Beau Tristan Bentley",
                        "Hunter Uriah Mathew Clarke",
                        "Leo Gardner",
                        "Vaughn Lewis",
                        "London Lindsey",
                        "Mikayla Lopez",
                        "Janet Parsons",
                        "Frankie Conner Ritter",
                        "Shelby Nathan Yoder"),
                sorted);
    }

    @Test
    void falls_back_to_given_names_when_last_names_match() {
        assertEquals(
                List.of("Ada Smith", "Bea Smith", "Cat Smith"),
                sort("Cat Smith", "Ada Smith", "Bea Smith"));
    }

    @Test
    void compares_given_names_left_to_right() {
        assertEquals(
                List.of("Ada Bea Smith", "Ada Cat Smith"),
                sort("Ada Cat Smith", "Ada Bea Smith"));
    }

    @Test
    void puts_the_shorter_name_first_when_the_given_names_are_a_prefix() {
        assertEquals(
                List.of("Ada Smith", "Ada Bea Smith"),
                sort("Ada Bea Smith", "Ada Smith"));
    }

    @Test
    void ignores_case_when_ordering() {
        assertEquals(
                List.of("ada archer", "Bea Bentley"),
                sort("Bea Bentley", "ada archer"));
    }

    @Test
    void sorts_an_empty_list() {
        assertEquals(List.of(), sort());
    }

    private List<String> sort(String... lines) {
        List<Name> names = Arrays.stream(lines).map(Name::parse).toList();
        return sorter.sort(names).stream().map(Name::toString).toList();
    }
}
