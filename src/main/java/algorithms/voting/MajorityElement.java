package algorithms.voting;

// Boyer-Moore majority vote
// Time complexity O(n), memory complexity O(1)
// Assumes that the majority element (more than n / 2 times) always exists
public class MajorityElement {
    public int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0;

        for (int i : nums) {
            if (count == 0) {
                candidate = i;
            }
            if (i == candidate) {
                count++;
            } else {
                count--;
            }
        }
        return candidate;
    }

    public static void main(String[] args) {
        var solution = new MajorityElement();

        System.out.println(solution.majorityElement(new int[]{3, 2, 3}));             // 3
        System.out.println(solution.majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2})); // 2
        System.out.println(solution.majorityElement(new int[]{1}));                   // 1
        System.out.println(solution.majorityElement(new int[]{6, 5, 5}));             // 5
    }
}
