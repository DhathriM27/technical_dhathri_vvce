package DAY2.SESSION1_2_3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// Student class
class Student {

    String name;
    int marks;

    // constructor
    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    // toString method
    public String toString() {
        return name + " - " + marks;
    }
}

public class Std_orderByMarks {

    public static void main(String[] args) {

        // create list
        List<Student> student = new ArrayList<>();

        // add values
        student.add(new Student("Alex", 100));//index 0
        student.add(new Student("John", 85));//index 1
        student.add(new Student("Siri", 95));
        student.add(new Student("David", 75));

        // sort by descending marks
        Collections.sort(student, new Comparator<Student>() {

            public int compare(Student s1, Student s2) {
                return s2.marks - s1.marks;
            }
        });

        // print students
        System.out.println("Students sorted by marks (Descending):");

        for (Student s : student) {
            System.out.println(s);
        }
    }
}