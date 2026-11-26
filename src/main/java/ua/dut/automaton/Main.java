package ua.dut.automaton;

public class Main {
    public static void main(String[] args) {
        Automaton naive = new NaiveTestAutomaton();
        Automaton fixed = new TestAutomaton();
        String[] inputs = args.length > 0 ? args
                : new String[]{"abcTES", "TEST", "myTESTcase", "TE", "TTEST", "TETEST", "abTTEST", "hello"};

        System.out.printf("%-12s %-8s %-8s%n", "рядок", "простий", "виправл.");
        for (String s : inputs) {
            System.out.printf("%-12s %-8s %-8s%n", s, naive.run(s), fixed.run(s));
        }
    }
}
