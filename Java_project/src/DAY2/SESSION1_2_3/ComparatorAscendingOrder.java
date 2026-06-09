package DAY2.SESSION1_2_3;

import java.util.*;

public class ComparatorAscendingOrder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // First List
        List<Integer> list = new ArrayList<>();

        System.out.println("Enter 5 values for Ascending Order:");

        for (int i = 0; i < 5; i++) {
            int addValues = sc.nextInt();
            list.add(addValues);
        }

        // Ascending Sort
        Collections.sort(list, new Comparator<Integer>() {

            public int compare(Integer a, Integer b) {
                return a - b;
            }
        });

        // Second List
        List<Integer> list1 = new ArrayList<>();

        System.out.println("Enter 5 values for Descending Order:");

        for (int j = 0; j < 5; j++) {
            int addValues1 = sc.nextInt();
            list1.add(addValues1);
        }

        // Descending Sort
        Collections.sort(list1, new Comparator<Integer>() {

            public int compare(Integer a, Integer b) {
                return b - a;
            }
        });

        // Print Results
        System.out.println("Sorted List in Ascending Order:");
        System.out.println(list);

        System.out.println("Sorted List in Descending Order:");
        System.out.println(list1);

        sc.close();
    }
}