package ua.dut.automaton;

public interface Automaton {
    // повертає "F" якщо слово TEST знайдено, інакше номер стану в якому зупинився автомат
    String run(String input);
}
