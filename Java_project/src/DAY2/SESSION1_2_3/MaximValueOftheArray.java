package DAY2.SESSION1_2_3;

import java.util.*;

public class MaximValueOftheArray {

    // method
    public static void maxWindowSum(int[] nums) {

        int windowSum = 0;

        // first window of size 2
        for (int i = 0; i < 2; i++) {
            windowSum += nums[i];
        }

        int maxSum = windowSum;

        // store pair indices
        int start = 0;
        int end = 1;


        // slide the window
        for (int i = 2; i < nums.length; i++) {

            // add next element
            windowSum += nums[i];

            // remove previous element
            windowSum -= nums[i - 2];

            // update maximum
            if (windowSum > maxSum) {

                maxSum = windowSum;

                start = i - 1;
                end = i;
            }
        }

        // output
        System.out.println("Maximum sum of the pair is:");
        System.out.println(maxSum);

        System.out.println("The pair is:");
        System.out.println(nums[start] + " " + nums[end]);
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

        // validation
        if (n < 2) {
            System.out.println("Array must contain at least 2 elements");
            return;
        }

        // function call
        maxWindowSum(nums);

        sc.close();
    }
}