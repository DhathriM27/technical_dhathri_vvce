package DAY2.SESSION1_2_3;

public class SubscriptRenewalWindow {

    // method
    public static int longestWindow(int[] values, int k) {

        int left = 0;
        int maxlen = 0;

        for (int right = 0; right < values.length; right++) {

            while (values[right] - values[left] > k) {
                left++;
            }

            maxlen = Math.max(maxlen, right - left + 1);
        }

        return maxlen;
    }

    // main method
    public static void main(String[] args) {

        int[] values = {1, 3, 4, 6, 8, 10};

        int k = 3;

        int result = longestWindow(values, k);

        System.out.println("The maximum window length is:");
        System.out.println(result);
    }
}