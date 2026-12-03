package collections;

import org.junit.jupiter.api.Test;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayVsListTasksTest {

    @Test
    void testRemoveElement() {
        int[] input = {1, 2, 3, 2, 4, 2};
        int[] expected = {1, 3, 4};
        assertArrayEquals(expected, ArrayVsListTasks.removeElement(input, 2));

        // Edge case: target is not in array
        int[] noTarget = {1, 3, 5};
        assertArrayEquals(noTarget, ArrayVsListTasks.removeElement(noTarget, 2));

        // Edge case: all elements are target
        int[] allTarget = {2, 2, 2};
        assertArrayEquals(new int[0], ArrayVsListTasks.removeElement(allTarget, 2));

        // Edge case: empty array
        assertArrayEquals(new int[0], ArrayVsListTasks.removeElement(new int[0], 2));
    }

    @Test
    void testRemoveShortWords() {
        List<String> words = new ArrayList<>(Arrays.asList("Java", "is", "fun", "code", "backend", "go"));
        ArrayVsListTasks.removeShortWords(words, true);
        List<String> expected = List.of("Java", "code", "backend");
        assertEquals(expected, words);
    }

    @Test
    void testListToArray() {
        List<String> list = List.of("Alpha", "Beta", "Gamma");
        String[] result = ArrayVsListTasks.listToArray(list);
        assertArrayEquals(new String[]{"Alpha", "Beta", "Gamma"}, result);
    }

    @Test
    void testPrimitiveArrayToList() {
        int[] input = {5, 10, 15};
        List<Integer> result = ArrayVsListTasks.primitiveArrayToList(input);
        assertEquals(List.of(5, 10, 15), result);
    }
}
