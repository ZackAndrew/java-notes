package collections;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class QueueDequeTasksTest {

    @Test
    void testIsBalanced() {
        assertTrue(QueueDequeTasks.isBalanced("()[]{}"));
        assertTrue(QueueDequeTasks.isBalanced("([{}])"));
        assertTrue(QueueDequeTasks.isBalanced("a(b)c"));
        assertTrue(QueueDequeTasks.isBalanced(""));

        assertFalse(QueueDequeTasks.isBalanced("(]"));
        assertFalse(QueueDequeTasks.isBalanced("(("));
        assertFalse(QueueDequeTasks.isBalanced(")"));
        assertFalse(QueueDequeTasks.isBalanced("([)]"));
    }

    @Test
    void testKSmallest() {
        assertEquals(List.of(1, 2, 3), QueueDequeTasks.kSmallest(new int[]{5, 1, 4, 2, 3}, 3));
        assertEquals(List.of(1, 1, 2), QueueDequeTasks.kSmallest(new int[]{2, 1, 3, 1}, 3));
        assertEquals(List.of(7), QueueDequeTasks.kSmallest(new int[]{7}, 5));
        assertEquals(List.of(), QueueDequeTasks.kSmallest(new int[]{4, 2}, 0));
    }

    @Test
    void testExecutionOrder() {
        List<QueueDequeTasks.Task> tasks = List.of(
                new QueueDequeTasks.Task("write", 2),
                new QueueDequeTasks.Task("deploy", 5),
                new QueueDequeTasks.Task("test", 3));
        assertEquals(List.of("deploy", "test", "write"), QueueDequeTasks.executionOrder(tasks));
        assertEquals(List.of(), QueueDequeTasks.executionOrder(List.of()));
    }

    @Test
    void testIsPalindrome() {
        assertTrue(QueueDequeTasks.isPalindrome("level"));
        assertTrue(QueueDequeTasks.isPalindrome("abba"));
        assertTrue(QueueDequeTasks.isPalindrome("a"));
        assertTrue(QueueDequeTasks.isPalindrome(""));

        assertFalse(QueueDequeTasks.isPalindrome("abc"));
        assertFalse(QueueDequeTasks.isPalindrome("Aba"));
    }
}
