package algorithms;

import java.util.Arrays;

class MergeSortedArray {
    // Time: O(m + n) - every element is written at most once
    // Space: O(1) - merged in place
    // nums1 is filled from the end, because the free space is there,
    // so elements that are not processed yet are never overwritten
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int k = nums1.length - 1;
        int j = n - 1;
        int i = m - 1;
        while (j >= 0 && i >= 0) {
            if (nums2[j] >= nums1[i]) {
                nums1[k] = nums2[j];
                k--;
                j--;
            } else {
                nums1[k] = nums1[i];
                i--;
                k--;
            }
        }
        // the rest of nums2; the rest of nums1 is already in place
        while (j >= 0) {
            nums1[k] = nums2[j];
            j--;
            k--;
        }
    }

    public static void main(String[] args) {
        MergeSortedArray obj = new MergeSortedArray();

        int[] a = {1, 2, 3, 0, 0, 0};
        obj.merge(a, 3, new int[]{2, 5, 6}, 3);
        System.out.println(Arrays.toString(a)); // [1, 2, 2, 3, 5, 6]

        int[] b = {4, 5, 6, 0, 0, 0};
        obj.merge(b, 3, new int[]{1, 2, 3}, 3);
        System.out.println(Arrays.toString(b)); // [1, 2, 3, 4, 5, 6]

        int[] c = {0};
        obj.merge(c, 0, new int[]{1}, 1);
        System.out.println(Arrays.toString(c)); // [1]

        int[] d = {1};
        obj.merge(d, 1, new int[]{}, 0);
        System.out.println(Arrays.toString(d)); // [1]
    }
}
