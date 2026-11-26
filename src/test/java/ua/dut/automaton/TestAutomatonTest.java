package ua.dut.automaton;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TestAutomatonTest {
    private final Automaton automaton = new TestAutomaton();

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource({
            "TEST, F",
            "abcTES, 3",
            "TE, 2",
            "T, 1",
            "TT, 1",
            "abc, 0",
            "TESX, 0",
            "TEST_after, F",
            "'', 0"
    })
    void detectsWord(String input, String expected) {
        assertEquals(expected, automaton.run(input));
    }

    @ParameterizedTest(name = "виправлений автомат знаходить TEST у {0}")
    @ValueSource(strings = {"TTEST", "TETEST", "TESTEST", "TETTEST", "TTTTEST", "abTESTEST"})
    void findsOverlapping(String input) {
        assertEquals("F", automaton.run(input));
    }

    // перевірка що виправлений автомат збігається з String.contains на багатьох рядках
    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5, 6, 7, 8})
    void sameAsContains(int length) {
        char[] alphabet = {'T', 'E', 'S', 'x'};
        int total = (int) Math.pow(alphabet.length, length);
        for (int n = 0; n < total; n++) {
            StringBuilder sb = new StringBuilder();
            int x = n;
            for (int i = 0; i < length; i++) {
                sb.append(alphabet[x % alphabet.length]);
                x /= alphabet.length;
            }
            String s = sb.toString();
            assertEquals(s.contains("TEST"), automaton.run(s).equals("F"), "рядок " + s);
        }
    }
}
