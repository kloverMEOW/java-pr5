package ua.dut.automaton;

// простий автомат за схемою: 0 -T-> 1 -E-> 2 -S-> 3 -T-> F
// при будь-якому іншому символі повертається в стан 0
public class NaiveTestAutomaton implements Automaton {
    private static final String WORD = "TEST";

    @Override
    public String run(String input) {
        int state = 0;
        for (char c : input.toCharArray()) {
            if (c == WORD.charAt(state)) {
                state++;
                if (state == WORD.length()) {
                    return "F";
                }
            } else {
                state = 0;
            }
        }
        return String.valueOf(state);
    }
}
