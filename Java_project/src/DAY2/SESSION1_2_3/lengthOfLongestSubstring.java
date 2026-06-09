package DAY2.SESSION1_2_3;
import java.util.HashSet;
import java.util.Set;

public class lengthOfLongestSubstring {
     public static int lengthOflongestSubString(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0;
        int right;
        int maxlen = 0;
        for (right = 0; right < s.length(); right++) {
            char current = s.charAt(right);
            while (set.contains(current)) {
                set.remove(s.charAt(left));
                left++;
            }
            set.add(current);
            maxlen = Math.max(maxlen, right - left + 1);
        }
        return maxlen;
    }
    public static void main(String[] args) {

        String name="RAMASWAMY";

        int result = lengthOflongestSubString(name);

        System.out.println("The maximum window length is:");
        System.out.println(result);
    }
}
