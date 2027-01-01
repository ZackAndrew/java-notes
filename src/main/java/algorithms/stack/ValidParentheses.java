package algorithms.stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

// Time complexity O(n), memory complexity O(n)
public class ValidParentheses {
    public boolean isValid(String s) {
        Map<Character, Character> pairs = new HashMap<>();
        pairs.put(')', '(');
        pairs.put('}', '{');
        pairs.put(']', '[');

        Deque<Character> deque = new ArrayDeque<>();

        for (Character c : s.toCharArray()) {
            if (pairs.containsKey(c)) {
                // equals(), not ==: both sides are Character objects
                if (!deque.isEmpty() && deque.peek().equals(pairs.get(c))) {
                    deque.pop();
                } else {
                    return false;
                }
            } else {
                deque.push(c);
            }
        }
        return deque.isEmpty();
    }

    public static void main(String[] args) {
        var solution = new ValidParentheses();

        System.out.println(solution.isValid("()[]{}")); // true
        System.out.println(solution.isValid("{[]}"));   // true
        System.out.println(solution.isValid("(]"));     // false
        System.out.println(solution.isValid("(("));     // false
        System.out.println(solution.isValid("]"));      // false
    }
}
