# ПР5 Скінченний автомат для пошуку слова TEST

`NaiveTestAutomaton` простий автомат за схемою з завдання, `TestAutomaton` виправлений варіант,
який не губить слово у рядках типу TTEST чи TETEST. Тести параметризовані (JUnit 5).

```
mvn test
java -cp target/classes ua.dut.automaton.Main
```
