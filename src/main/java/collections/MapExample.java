package collections;

import java.util.HashMap;
import java.util.Map;

public class MapExample {
    public static void main(String[] args) {
        Map<String, Integer> peopleAge = new HashMap<>();
        // collection to store <key, value> elements, the key has to be unique, order is not guaranteed

        System.out.println(peopleAge.put("John", 18));
        // put() returns null for a new key
        peopleAge.put("Jane", 20);
        peopleAge.put("Anna", 20);
        System.out.println(peopleAge.put("John", 20));
        // for an existing key put() replaces the value and returns the old one (18)

        System.out.println(peopleAge);
        System.out.println(peopleAge.get("John"));
        // if we get() by key, we get value

        System.out.println("Alisa's age: " + peopleAge.get("Alisa"));
        // if the key does not exist we get null
        System.out.println("Alisa's age: " + peopleAge.getOrDefault("Alisa", 18));
        // if the key does not exist we get default value

        for (Map.Entry<String, Integer> entry : peopleAge.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        String[] strings = {"java", "git", "java", "sql", "java", "git"};
        Map<String, Integer> stringCount = new HashMap<>();
        for (String string : strings) {
            stringCount.put(string, stringCount.getOrDefault(string, 0) + 1);
        }
        System.out.println(stringCount);
    }
}

/*
List - it is better to use list when we need a collection with possible duplicates,
it stores insertion order and allows getting element by index
Example: list products in a store bucket

Set - it is better to use when we need a collection of unique elements
Example: set of tokens

Map - it is better to use map when we have a unique key for every element in collection
(finding element by key is much faster)
Example: <EmployeeId, Name>
 */


/*
Why is lookup by key in HashMap faster than searching in ArrayList?

ArrayList has to compare elements one by one using equals(), so the search is O(n).
HashMap uses hashCode() of the key to calculate the bucket where the entry is stored,
and then uses equals() only for the entries in that bucket, so lookup is O(1) on average.

If many keys land in the same bucket (collisions), lookup gets slower. Since Java 8 a large
bucket can be turned into a balanced tree, which usually keeps lookup at O(log n).
That is why equal objects must have equal hash codes: always override equals() and hashCode() together.
 */
