package ua.dut.automaton;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NaiveTestAutomatonTest {
    private final Automaton automaton = new NaiveTestAutomaton();

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource({
            "TEST, F",
            "abcTES, 3",
            "myTESTcase, F",
            "TE, 2",
            "T, 1",
            "abc, 0",
            "TESX, 0",
            "test, 0",
            "xxTESTxxTE, F",
            "'', 0"
    })
    void detectsWord(String input, String expected) {
        assertEquals(expected, automaton.run(input));
    }

    // рядки де TEST є, але простий автомат його пропускає
    @ParameterizedTest(name = "простий автомат помиляється на {0}")
    @CsvSource({
            "TTEST, 1",
            "TETEST, 1",
            "TETESTX, 0",
            "xTTEST, 1"
    })
    void naiveMissesOverlaps(String input, String naiveResult) {
        assertEquals(naiveResult, automaton.run(input));
    }
}
