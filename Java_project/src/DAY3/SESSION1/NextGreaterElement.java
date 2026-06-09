package DAY3.SESSION1;

import java.util.*;

public class NextGreaterElement {

    public static void main(String[] args) {

        // Input array
        int[] nums = {2, 1, 2, 4, 3};

        // Size of array
        int n = nums.length;

        // Array to store answers
        int[] ans = new int[n];

        // Stack stores INDEXES of elements
        Stack<Integer> stack = new Stack<>();


        // Initially fill answer array with -1
        // Assume no greater element exists
        for (int i = 0; i < n; i++) {
            ans[i] = -1;
        }


        // Traverse array from left to right
        for (int i = 0; i < n; i++) {

            /*
             While stack is not empty AND
             current element is greater than element at stack top index
            */
            while (!stack.isEmpty() &&
                    nums[i] > nums[stack.peek()]) {

                // Remove index from stack
                int index = stack.pop();

                // Current element becomes next greater element
                ans[index] = nums[i];
            }

            // Push current index into stack
            stack.push(i);
        }


        // Print final answer
        for (int i = 0; i < n; i++) {

            System.out.println(nums[i] + " -> " + ans[i]);
        }
    }
}