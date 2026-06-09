package DAY2.SESSION1_2_3;

import java.util.Scanner;

public class FixedWindowMaximumSum {

    // method
    public static int maxWindowSum(int[] nums, int k) {

        int windowSum = 0;

        // calculate first window sum
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        int maxSum = windowSum;

        // slide the window
        for (int i = k; i < nums.length; i++) {

            // add next element
            windowSum += nums[i];

            // remove previous element
            windowSum -= nums[i - k];

            // update maximum
            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // input size
        System.out.println("Enter number of elements:");
        int n = sc.nextInt();

        int[] nums = new int[n];

        // input array
        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        // input window size
        System.out.println("Enter window size k:");
        int k = sc.nextInt();

        // validation
        if (k > n) {
            System.out.println("Window size cannot be greater than array size");
            return;
        }

        // function call
        int result = maxWindowSum(nums, k);

        // output
        System.out.println("Maximum sum of subarray of size " + k + " is:");
        System.out.println(result);

        sc.close();
    }
}