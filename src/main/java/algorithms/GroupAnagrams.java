package algorithms;

import java.util.*;

public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String s: strs){
            String sortedString = sortStr(s);

            map.putIfAbsent(sortedString, new ArrayList<>());
            map.get(sortedString).add(s);
        }
        return toList(map);
    }

    private String sortStr(String s){
        char[] charArray = s.toCharArray();
        Arrays.sort(charArray);
        return new String(charArray);
    }

    private List<List<String>> toList(Map<String, List<String>> map){
        List<List<String>> result = new ArrayList<>();
        for(List<String> l: map.values()){
            result.add(l);
        }
        return result;
    }
}