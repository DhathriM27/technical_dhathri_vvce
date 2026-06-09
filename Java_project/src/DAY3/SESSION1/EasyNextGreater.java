package DAY3.SESSION1;
import java.util.*;
public class EasyNextGreater {
    
    public static void main(String[] args) {
        int[] nums = { 2, 1, 2, 4, 3 };
        int n = nums.length;
        int[] ans = new int[n];
        Arrays.fill(ans, -1);
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (nums[j] > nums[i]) {
                    ans[i] = nums[j];
                    break;
                }
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.println(nums[i] + "->" + ans[i]);
        }
    }
}

