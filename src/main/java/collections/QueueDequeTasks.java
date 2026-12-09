package collections;

import java.util.*;

/**
 * Практичні завдання: Queue, Deque, ArrayDeque, PriorityQueue
 * <p>
 * Інструкція:
 * 1. Реалізуй методи, де стоїть "throw new UnsupportedOperationException("TODO")".
 * 2. Перевіряй себе через main() або тести в QueueDequeTasksTest (поки не зробиш завдання, тести падають).
 * 3. Дай відповіді на теоретичні питання в коментарі наприкінці файлу (англійською).
 * 4. Окремо створи QueueExample.java у цьому пакеті (завдання 6).
 */
public class QueueDequeTasks {

    // =========================================================================
    // ЗАВДАННЯ 1: ArrayDeque як стек (Level: Basic)
    // =========================================================================

    /**
     * Перевіряє, чи правильно розставлені дужки в рядку. Є три види дужок: (), [], {}.
     * Інші символи ігноруємо.
     * <p>
     * Приклади: "()[]{}" -> true, "([{}])" -> true, "(]" -> false, "(" -> false, ")" -> false, "" -> true.
     * <p>
     * Підказка: відкриваючу дужку кладемо в стек, закриваючу порівнюємо з верхівкою.
     * Використай Deque<Character> з реалізацією ArrayDeque і методи push/pop/peek.
     * Що буде, якщо викликати pop() на порожньому стеку? Як цього уникнути?
     */
    public static boolean isBalanced(String s) {
        char[] arr = s.toCharArray();
        Deque<Character> deque = new ArrayDeque<>();
        Map<Character, Character> map = new HashMap<>();
        map.put(')', '(');
        map.put(']', '[');
        map.put('}', '{');

        for (char c : arr) {
            if (map.containsKey(c)) {
                if (!deque.isEmpty() && deque.peek().equals(map.get(c))) {
                    deque.pop();
                } else return false;
            } else if (map.containsValue(c)) {
                deque.push(c);
            }
        }
        return deque.isEmpty();
    }


    // =========================================================================
    // ЗАВДАННЯ 2: PriorityQueue з природним порядком (Level: Basic)
    // =========================================================================

    /**
     * Повертає k найменших чисел з масиву в порядку зростання.
     * Якщо k більше за довжину масиву, повертає всі числа. Якщо k = 0, повертає порожній список.
     * <p>
     * Приклад: nums = [5, 1, 4, 2, 3], k = 3 -> [1, 2, 3]
     * <p>
     * Використай PriorityQueue<Integer> і метод poll(). Сам масив не сортуй.
     */
    public static List<Integer> kSmallest(int[] nums, int k) {
        Queue<Integer> pq = new PriorityQueue<>();
        for (int n : nums) {
            pq.offer(n);
        }

        List<Integer> res = new ArrayList<>();

        while (res.size() < k && !pq.isEmpty()) {
            res.add(pq.poll());
        }
        return res;
    }

    // =========================================================================
    // ЗАВДАННЯ 3: PriorityQueue з Comparator (Level: Junior Gotcha)
    // =========================================================================

    public record Task(String name, int priority) {
    }

    /**
     * Повертає назви задач у порядку виконання: спочатку з НАЙБІЛЬШИМ пріоритетом.
     * <p>
     * Приклад: (write, 2), (deploy, 5), (test, 3) -> [deploy, test, write]
     * <p>
     * УВАГА: PriorityQueue за замовчуванням віддає найменший елемент.
     * Потрібен Comparator. Задачі з однаковим пріоритетом у тестах не зустрічаються.
     */
    public static List<String> executionOrder(List<Task> tasks) {

        Queue<Task> pq = new PriorityQueue<>(Comparator.comparingInt(Task::priority).reversed());

        List<String> res = new ArrayList<>();
        for (Task task : tasks) {
            pq.offer(task);
        }

        while (!pq.isEmpty()) {
            res.add(pq.poll().name());
        }
        return res;
    }

    // =========================================================================
    // ЗАВДАННЯ 4: Deque з обох кінців (Level: Interview Classic)
    // =========================================================================

    /**
     * Перевіряє, чи є рядок паліндромом (читається однаково в обидва боки).
     * Регістр враховуємо: "Aba" -> false. Порожній рядок і один символ -> true.
     * <p>
     * Приклади: "level" -> true, "abba" -> true, "abc" -> false.
     * <p>
     * Завантаж символи в ArrayDeque і порівнюй pollFirst() з pollLast().
     * Подумай, коли цикл треба зупинити, якщо довжина непарна.
     */
    public static boolean isPalindrome(String s) {
        Deque<Character> dq = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            dq.offer(c);
        }
        while (dq.size() > 1) {
            if (!dq.pollFirst().equals(dq.pollLast())) {
                return false;
            }
        }
        return true;
    }

    // =========================================================================
    // ЗАВДАННЯ 5: Теорія (Напиши відповіді прямо в коментарях, англійською)
    // =========================================================================
    /*
     * ПИТАННЯ 5.1:
     * Queue<String> queue = new ArrayDeque<>();
     * Що поверне або кине кожен виклик на ПОРОЖНІЙ черзі і чому існують обидва набори методів?
     *   queue.poll();     // null
     *   queue.remove();   // NoSuchElementException
     *   queue.peek();     // null
     *   queue.element();  // NoSuchElementException
     * Твоя відповідь: poll() and peek() return null if the queue is empty, but remove() and element() throw an exception.
     * It's needed because for some applications an empty queue is normal (we just wait for new tasks),
     * and for others it is a bug in the program, so it is better to fail immediately with an exception.
     * Also remove() does the same as poll(): it removes and returns the first element.
     *
     * ПИТАННЯ 5.2:
     * Queue<Integer> pq = new PriorityQueue<>(List.of(5, 1, 4, 2, 3));
     * Що надрукує System.out.println(pq)? Чи гарантовано, що числа будуть відсортовані?
     * А що надрукують 5 викликів poll() підряд? Чому?
     * Твоя відповідь: println will print the elements in the internal heap order, in this case [1, 2, 4, 5, 3].
     * Sorted order is not guaranteed, only the first element is the smallest.
     * But 5 calls of poll() will return 1, 2, 3, 4, 5, because each poll() takes the smallest element.
     *
     * ПИТАННЯ 5.3:
     * Що буде, якщо додати null в ArrayDeque? А в PriorityQueue? А в LinkedList? Чому?
     * Твоя відповідь: ArrayDeque throws NullPointerException because poll() returns null when the queue is empty,
     * so null can't be an element (we couldn't tell it from "empty").
     * PriorityQueue also throws NullPointerException because it can't compare null to other elements.
     * In LinkedList you can add null, but then poll() returns null and we can't tell it from an empty queue.
     *
     * ПИТАННЯ 5.4:
     * Яку колекцію ти візьмеш і чому?
     *   а) черга завдань, які обробляються в порядку надходження;
     *   б) історія "Назад" у браузері;
     *   в) планувальник, де термінові завдання обганяють звичайні;
     *   г) список, з якого потрібно брати і додавати з обох кінців.
     * Твоя відповідь:
     * а) Queue
     * б) Deque
     * в) priority queue
     * г) deque
     *
     * ПИТАННЯ 5.5 (співбесіда):
     * Чому замість класу Stack і замість LinkedList радять брати ArrayDeque?
     * Твоя відповідь:
     * Stack is a legacy class from Java 1.0. It extends Vector, its methods are synchronized (slower)
     * and it allows access by index, which breaks the idea of a stack. ArrayDeque replaces it.
     * Every element in LinkedList saves references of previous and next element, so that it uses more memory and has slower iteration than ArrayDeque which stores elements as an Array
     */

    // =========================================================================
    // ЗАВДАННЯ 6: Свій приклад
    // =========================================================================
    /*
     * Створи файл QueueExample.java у пакеті collections за зразком SetExample і MapExample:
     *  - Queue: offer, poll, peek;
     *  - ArrayDeque як черга і як стек (push/pop);
     *  - PriorityQueue: числа, і рядки з Comparator;
     *  - наприкінці коментар "коли що брати".
     */

    // =========================================================================
    // MAIN: швидка самоперевірка
    // =========================================================================
    public static void main(String[] args) {
        System.out.println("Завдання 1 (очікуємо true, false): "
                + isBalanced("([{}])") + ", " + isBalanced("(]"));
        System.out.println("Завдання 2 (очікуємо [1, 2, 3]): " + kSmallest(new int[]{5, 1, 4, 2, 3}, 3));
        System.out.println("Завдання 3 (очікуємо [deploy, test, write]): " + executionOrder(List.of(
                new Task("write", 2), new Task("deploy", 5), new Task("test", 3))));
        System.out.println("Завдання 4 (очікуємо true, false): "
                + isPalindrome("level") + ", " + isPalindrome("abc"));
    }
}
