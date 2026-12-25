# java-notes

Мої нотатки та практика з Java Core: невеликі приклади, вправи й міні-проєкти.

## Структура

| Пакет | Що всередині |
|---|---|
| [`basics`](src/main/java/basics) | Статичні поля, масиви, текстові блоки, enum |
| [`oop.inheritance`](src/main/java/oop/inheritance) | Наслідування та перевизначення методів |
| [`collections`](src/main/java/collections) | Масиви, `List`, `Set`, `Map`, дженерики |
| [`algorithms`](src/main/java/algorithms) | Алгоритмічні задачі (Group Anagrams, Two Sum, Contains Duplicate, Valid Anagram, First Unique Character, Valid Palindrome, Reverse String, Merge Sorted Array, Best Time to Buy and Sell Stock, Maximum Average Subarray) |
| [`headfirst`](src/main/java/headfirst) | Вправи з книги Head First Java |
| [`projects.enigma`](src/main/java/projects/enigma) | Симулятор «Енігми» та перебір позицій роторів |
| [`projects.timer`](src/main/java/projects/timer) | Графічний таймер на Swing |

Тести на JUnit лежать у [`src/test/java`](src/test/java).

## Запуск

Потрібні JDK 17+ і Maven.

```bash
mvn test
java -cp target/classes projects.enigma.EnigmaCipher
```

## Ліцензія

[MIT](LICENSE)
