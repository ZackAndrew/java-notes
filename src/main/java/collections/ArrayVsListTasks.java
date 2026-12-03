package collections;

import java.util.*;

/**
 * Практичні завдання: Java Array vs Java List
 * Твій ментор: Antigravity
 * <p>
 * Інструкція:
 * 1. Реалізуй методи з коментарями "// TODO: Реалізуй мене".
 * 2. Запусти метод main() або тести в ArrayVsListTasksTest, щоб перевірити свою роботу.
 * 3. Напиши свої відповіді на теоретичні питання в коментарях.
 */
public class ArrayVsListTasks {

    // =========================================================================
    // ЗАВДАННЯ 1: Ручне керування пам'яттю у масиві (Level: Basic)
    // =========================================================================

    /**
     * Повертає новий масив, у якому видалено всі входження числа target.
     * <p>
     * ВАЖЛИВО:
     * - Використовуй ТІЛЬКИ звичайні масиви (ніяких ArrayList, List, Streams).
     * - Новий масив повинен мати точну довжину (без зайвих нулів наприкінці).
     * <p>
     * Приклад: arr = [1, 2, 3, 2, 4, 2], target = 2 -> результат: [1, 3, 4]
     */
    public static int[] removeElement(int[] arr, int target) {
        int newSize = 0;
        for (int i : arr) {
            if (i != target) newSize++;
        }

        int[] newArr = new int[newSize];
        int index = 0;
        for (int i : arr) {
            if (i != target) newArr[index++] = i;
        }
        return newArr;
    }


    // =========================================================================
    // ЗАВДАННЯ 2: Безпечне видалення з List (Level: Junior Gotcha)
    // =========================================================================

    /**
     * Видаляє зі списку всі рядки, довжина яких менша за 4 символи (word.length() < 4).
     * Список змінюється на місці (in-place).
     * <p>
     * УВАГА:
     * Звичайний цикл foreach (for (String s : words)) при виклику words.remove(...)
     * викине ConcurrentModificationException.
     * <p>
     * Спробуй реалізувати це:
     * Варіант А: через явний Iterator (класичний спосіб).
     * Варіант Б: за допомогою сучасного методу List/Collection в 1 рядок (Java 8+).
     */
    public static void removeShortWords(List<String> words, boolean oneLine) {
        if (oneLine) {
            words.removeIf(s -> s.length() < 4);
        } else {
            Iterator<String> iterator = words.iterator();
            while (iterator.hasNext()) {
                String s = iterator.next();
                if (s.length() < 4) iterator.remove();
            }
        }
    }


    // =========================================================================
    // ЗАВДАННЯ 3: Конвертація між Array та List (Level: Interview Classic)
    // =========================================================================

    /**
     * 3.1. Перетворює список List<String> у звичайний масив String[].
     * Зверни увагу на правильне використання методу toArray(...).
     */
    public static String[] listToArray(List<String> list) {
        return list.toArray(new String[0]);
    }

    /**
     * 3.2. Перетворює масив примітивів int[] у список об'єктів List<Integer>.
     * <p>
     * Чому Arrays.asList(arr) поверне List<int[]>, а не List<Integer>?
     * Напиши коректну конвертацію (можна через цикл або через IntStream).
     */
    public static List<Integer> primitiveArrayToList(int[] numbers) {
        List<Integer> list = new ArrayList<>();
        for (int n : numbers){
            list.add(n);
        }
            return list;
    }


    // =========================================================================
    // ЗАВДАННЯ 4: Теорія та спостереження (Напиши відповіді прямо в коментарях)
    // =========================================================================
    /*
     * ПИТАННЯ 4.1:
     * Що відбудеться у кожному випадку і ЧОМУ?
     *
     * Case A:
     *   List<String> l1 = Arrays.asList("A", "B", "C");
     *   l1.set(0, "Z"); // Що буде? Твоя відповідь: "A" в списку перетвориться на "Z"
     *   l1.add("D");    // Що буде? Твоя відповідь: "D" додасться на кінець списку під індексом 3
     *
     * Case B:
     *   List<String> l2 = List.of("A", "B", "C");
     *   l2.set(0, "Z"); // Що буде? Твоя відповідь: "A" в списку перетвориться на "Z"
     *   l2.add("D");    // Що буде? Твоя відповідь: "D" додасться на кінець списку під індексом 3
     *
     *
     * ПИТАННЯ 4.2 (Backend context):
     * Чому у реальних бекенд-сервісах (наприклад, контролерах чи сервісах Spring)
     * майже завжди повертають List<UserDto>, а не UserDto[]?
     * Коли масиви все ж таки незамінні?
     * Твоя відповідь: Because we usually can't predict how many users we will get from that endpoint, so List is
     * much more convenient in this case.
     */


    // =========================================================================
    // MAIN: Запусти цей метод для швидкої самоперевірки
    // =========================================================================
    public static void main(String[] args) {
        System.out.println("=== Запуск тестів ===");

        // Тест Завдання 1
        int[] original = {1, 2, 3, 2, 4, 2};
        int[] filtered = removeElement(original, 2);
        System.out.println("Завдання 1 (очікуємо [1, 3, 4]): " + Arrays.toString(filtered));

        // Тест Завдання 2
        List<String> words = new ArrayList<>(List.of("Java", "is", "fun", "code", "backend", "go"));
        removeShortWords(words, true);
        System.out.println("Завдання 2 (очікуємо [Java, code, backend]): " + words);

        List<String> words2 = new ArrayList<>(List.of("Java", "is", "fun", "code", "backend", "go"));
        removeShortWords(words2, true);
        System.out.println("Завдання 2 (очікуємо [Java, code, backend]): " + words);

        // Тест Завдання 3.1
        List<String> names = List.of("Anna", "Bohdan", "Oleg");
        String[] namesArray = listToArray(names);
        System.out.println("Завдання 3.1 (очікуємо [Anna, Bohdan, Oleg]): " + Arrays.toString(namesArray));

        // Тест Завдання 3.2
        int[] nums = {10, 20, 30};
        List<Integer> numsList = primitiveArrayToList(nums);
        System.out.println("Завдання 3.2 (очікуємо [10, 20, 30]): " + numsList);
    }
}
