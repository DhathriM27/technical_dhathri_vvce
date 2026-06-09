package DAY2.SESSION1_2_3;

import java.util.HashMap;
import java.util.Map;

public class WordFrequency {
    
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        String[] words = { "Apple", "Watermelon", "Chikku", "Orange", "Apple", "Orange", "Apple" };
        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }
        System.out.println("word frequency: ");
        for (Map.Entry<String, Integer> print : map.entrySet()) {
            System.out.println(print.getKey() + " " + print.getValue());
        }
        int maxCount = 0;
        String mostFreq = "";
        for (Map.Entry<String, Integer> i : map.entrySet()) {
            if (i.getValue() > maxCount) {
                maxCount = i.getValue();
                mostFreq = i.getKey();
            }
        }
        System.out.println("most frequent in map : " + mostFreq);
        System.out.println("unique words :");
        for (Map.Entry<String, Integer> i : map.entrySet()) {
            if (i.getValue() == 1) {
                System.out.println(i.getKey());
            }
        }
    }
}
