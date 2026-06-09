package Practise;

import java.util.Arrays;
import java.util.Scanner;

public class LongestCommonPrefix {

    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";

        Arrays.sort(strs);
        String first = strs[0];
        String last = strs[strs.length - 1];

        int i = 0;
        while (i < first.length() && i < last.length() && first.charAt(i) == last.charAt(i)) {
            i++;
        }
        return first.substring(0, i);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of strings: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume the newline

        String[] strs = new String[n];
        System.out.println("Enter " + n + " strings:");
        for (int i = 0; i < n; i++) {
            strs[i] = sc.nextLine();
        }

        LongestCommonPrefix obj = new LongestCommonPrefix();
        String result = obj.longestCommonPrefix(strs);

        System.out.println("Longest Common Prefix: \"" + result + "\"");

        sc.close();
    }
}