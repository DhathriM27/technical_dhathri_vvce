package DAY3.SESSION1;
import java.util.*;

public class ThreeSum {
    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        int n = nums.length;

        for (int i = 0; i < n - 2; i++) {
        
         int left = i + 1;
            int right = n - 1;
            
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    //array-->list list is a wrapper class type so we use asList
                    //  method to convert array to list
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;

                    
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
    
        return result;
    }
    public static void main(String[] args){
        int[]nums={3,2,-1,-1,-2};
        System.out.println(threeSum(nums));
    }
}
