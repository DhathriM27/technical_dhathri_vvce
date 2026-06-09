package DAY3.SESSION1;

import java.util.Arrays;

public class KthLargestEleBruteForce {

    // Method to find kth largest element
    public int findKthLargest(int[] nums, int k) {

        // Sort array
        Arrays.sort(nums);

        // Return kth largest
        return nums[nums.length - k];
    }

    public static void main(String[] args) {

        KthLargestEleBruteForce obj =
                new KthLargestEleBruteForce();

        int[] nums = {3, 2, 1, 5, 6, 4};

        int k = 2;

        int ans = obj.findKthLargest(nums, k);

        System.out.println("Kth Largest Element = " + ans);
    }
}