package DAY3.SESSION1;
import java.util.*;

public class ReverseStringAndConcatenate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
System.out.println("enter the name");
        String input = sc.nextLine();

        int mid = input.length() / 2;

        String first = input.substring(0, mid);
        String second = input.substring(mid);//mid to end

        String rev1 = new StringBuilder(first).reverse().toString();//string in java is immutable stringbuilder
        //  makes it mutable and toString converts back to normal String
        String rev2 = new StringBuilder(second).reverse().toString();

        System.out.println(rev1 + rev2);
    }
}