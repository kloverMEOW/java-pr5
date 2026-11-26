package ua.dut.automaton;

// виправлений автомат: якщо символ не підійшов, але це T,
// то він може бути початком нового слова, тому йдемо в стан 1 а не в 0
public class TestAutomaton implements Automaton {

    @Override
    public String run(String input) {
        int state = 0;
        for (char c : input.toCharArray()) {
            state = next(state, c);
            if (state == 4) {
                return "F";
            }
        }
        return String.valueOf(state);
    }

    // таблиця переходів
    static int next(int state, char c) {
        switch (state) {
            case 0:
                return c == 'T' ? 1 : 0;
            case 1:
                if (c == 'E') return 2;
                return c == 'T' ? 1 : 0;
            case 2:
                if (c == 'S') return 3;
                return c == 'T' ? 1 : 0;
            case 3:
                return c == 'T' ? 4 : 0;
            default:
                return 4;
        }
    }
}
