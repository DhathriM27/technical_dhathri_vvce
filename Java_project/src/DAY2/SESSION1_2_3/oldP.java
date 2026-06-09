package DAY2.SESSION1_2_3;
import java.util.*;
public class oldP {
 
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Rahul");
        names.add("david");
        names.add("krunal");
        System.out.println(names);
        names.set(2, "Kangana");
        System.out.println(names);
        System.out.println(names.contains("david"));
        for (String i : names) {
            System.out.println(i);
            List<Integer> ll = new LinkedList<>();
        }
    }
}

