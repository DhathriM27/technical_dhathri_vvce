package DAY2.SESSION1_2_3;
import java.util.*;
public class SlidingWindowFixedsize {
     public static int fixedWindow(int[] nums){
         int currentSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {

            // Either start new subarray or continue old one
            currentSum = Math.max(nums[i], currentSum + nums[i]);

            // Update maximum sum
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
     }
    public static void main(String[] args) {
System.out.println("enter the no of elements");
Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
System.out.println("enter the elements");
for(int i=0;i<n;i++){
nums[i]=sc.nextInt();
}

        int result = fixedWindow(nums);

        System.out.println("The maximum window length is:");
        System.out.println(result);
    }
}
