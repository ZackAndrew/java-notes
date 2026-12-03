package collections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetExample {
    public static void main(String[] args) {
        Set<String> cities = new HashSet<>();
        // HashSet is used to store unique elements, doesn't keep insertion order
        System.out.println(cities.add("Washington"));
        System.out.println(cities.add("Alaska"));
        System.out.println(cities.add("California"));
        System.out.println(cities.add("Florida"));
        System.out.println(cities.add("Alaska"));
        // add() returns true if the element was added, false if it is already in the set

        System.out.println(cities);
        System.out.println("cities size: " + cities.size());
        // cities set will be with only one "Alaska" element insertion order is not guaranteed, size will be 4

        Set<String> linkedCities = new LinkedHashSet<>();
        // LinkedHashSet is used to store unique elements, keeps insertion order
        linkedCities.add("Washington");
        linkedCities.add("Alaska");
        linkedCities.add("California");
        linkedCities.add("Florida");
        linkedCities.add("Alaska");

        System.out.println(linkedCities);
        System.out.println("linkedCities size: " + linkedCities.size());
        // cities set will be with only one "Alaska" element in insertion order, size will be 4

        Set<String> treeCities = new TreeSet<>();
        // TreeSet is used to store unique elements, sort the elements
        treeCities.add("Washington");
        treeCities.add("Alaska");
        treeCities.add("California");
        treeCities.add("Florida");
        treeCities.add("Alaska");

        System.out.println(treeCities);
        System.out.println("treeCities size: " + treeCities.size());
        // cities set will be with only one "Alaska" element in sorted order, size will be 4

        int[] nums = {3, 1, 3, 7, 1, 9, 100, 20};
        Set<Integer> numsSet = new HashSet<>();
        for (int num : nums) {
            numsSet.add(num);
        }
        System.out.println(numsSet);
        // duplicates are removed. HashSet order depends on hash codes and is not guaranteed:
        // small numbers may look sorted, but with 100 and 20 they are not

    }
}
