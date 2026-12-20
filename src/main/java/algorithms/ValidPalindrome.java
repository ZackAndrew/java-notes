package algorithms;

class ValidPalindrome {
    // Time: O(n) - two pointers, each character is visited once
    // Space: O(1) - characters are read with charAt(), no extra array
    // Only letters and digits are compared, case is ignored
    public boolean isPalindrome(String s) {
        int l = 0;
        int r = s.length() - 1;

        while (l < r) {
            while (l < r && !Character.isLetterOrDigit(s.charAt(l))) {
                l++;
            }
            while (r > l && !Character.isLetterOrDigit(s.charAt(r))) {
                r--;
            }
            if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) return false;
            l++;
            r--;
        }
        return true;
    }

    public static void main(String[] args) {
        ValidPalindrome obj = new ValidPalindrome();
        System.out.println(obj.isPalindrome("A man, a plan, a canal: Panama")); // true
        System.out.println(obj.isPalindrome("race a car"));                     // false
        System.out.println(obj.isPalindrome("0P"));                             // false
        System.out.println(obj.isPalindrome(".,"));                             // true
    }
}
