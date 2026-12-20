package algorithms;

public class ReverseString {
    // Time: O(n) - two pointers, n/2 swaps
    // Space: O(1) - the array is reversed in place, only one temporary variable
    public void reverseString(char[] s) {
        int l = 0;
        int r = s.length - 1;

        while(l < r){
            char tmp = s[l];
            s[l] = s[r];
            s[r] = tmp;
            l++;
            r--;
        }
    }

    public static void main(String[] args) {
        ReverseString obj = new ReverseString();
        char[] s = {'h', 'e', 'l', 'l', 'o'};
        obj.reverseString(s);
        System.out.println(s); // olleh
    }
}
