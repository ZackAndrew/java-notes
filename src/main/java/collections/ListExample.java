package collections;

import java.util.ArrayList;
import java.util.List;

public class ListExample {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("andrew", "ola", "andrew", "alex"));
        // list stores collection of elements, allows duplicates and keeps insertion order
        System.out.println(names);

        System.out.println("First element: " + names.get(0));
        System.out.println("Last element: " + names.get(names.size() - 1));

        names.set(1, "Alex");
        System.out.println("After set: " + names);

        names.remove(1);
        System.out.println("Removed element by index 1: " + names);
        names.remove("andrew");
        System.out.println("Removed element by element \"andrew\": " + names);
//         there is still "andrew" element in list, because .remove()
//         finds only first suited element and delete it

        if (names.contains("alex")) System.out.println("index of alex is: " + names.indexOf("alex"));

        List<Integer> numbers = new ArrayList<>(List.of(10, 20, 30));
        numbers.remove(1);
        // Java used 1 as index because 1 is a primitive in this case
        System.out.println(numbers);

        numbers.remove((Integer) 10);
        // Boxed number 10 to Integer object to remove by element, not by index
        System.out.println(numbers);
    }
}
