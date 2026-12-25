// Comparator is an interface in the Java Collection Framework used to define custom sorting logic for objects.


import java.util.*;

class Student {

    String name;
    int age;
    int marks;

    Student(String name, int age, int marks) {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    public String toString() {
        return name + " | Age: " + age + " | Marks: " + marks;
    }
}

public class comparator {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student("Rahul", 22, 85));
        students.add(new Student("Aman", 20, 95));
        students.add(new Student("Jagjit", 21, 90));
        students.add(new Student("Karan", 23, 75));

        // Sort students by marks (ascending)
        Comparator<Student> marksComparator =
                (s1, s2) -> Integer.compare(s1.marks, s2.marks);

        students.sort(marksComparator);

        // Print sorted students
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
