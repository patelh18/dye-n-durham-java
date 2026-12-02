package namesorter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class NameTest {

    @Test
    void takes_the_last_token_as_the_last_name() {
        Name name = Name.parse("Hunter Uriah Mathew Clarke");

        assertEquals(List.of("Hunter", "Uriah", "Mathew"), name.givenNames());
        assertEquals("Clarke", name.lastName());
    }

    @Test
    void prints_back_as_a_single_spaced_name() {
        assertEquals("Marin Alvarez", Name.parse("  Marin   Alvarez ").toString());
    }

    @Test
    void rejects_a_name_without_a_given_name() {
        assertThrows(IllegalArgumentException.class, () -> Name.parse("Alvarez"));
    }

    @Test
    void rejects_a_name_with_more_than_three_given_names() {
        assertThrows(IllegalArgumentException.class, () -> Name.parse("One Two Three Four Smith"));
    }
}
