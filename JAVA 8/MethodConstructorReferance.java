
import java.util.*;
import java.util.function.*;

// Method Reference and Constructor Reference
// Method referance refer method without invoke it & use in place of lambda expression

// public class TEST{
// public static void test() { }
// public static void main(String[] args) {
// list.forEach(TEST::test); // method reference}

// :: operator is used for both

class Student {

    String name;

    // 1. No-Argument Constructor
    Student() {
        this.name = "Unknown";
    }

    // 2. Parameterized Constructor
    Student(String name) {
        this.name = name;
    }

    // Instance Method
    void display() {
        System.out.println("Name: " + name);
    }
}

public class MethodConstructorReference {

    // Static Method
    static void greet(String name) {
        System.out.println("Hello " + name);
    }

    public static void main(String[] args) {

        // =========================================
        // METHOD REFERENCE
        // =========================================

        // 1. Static Method Reference
        // Syntax: ClassName::staticMethod
        // Lambda: name -> MethodConstructorReference.greet(name)

        Consumer<String> c1 =
                MethodConstructorReference::greet;

        c1.accept("Jagjit");


        // 2. Instance Method Reference
        // Syntax: objectName::instanceMethod
        // Lambda: name -> obj.greet(name)

        MethodConstructorReference obj =
                new MethodConstructorReference();

        Consumer<String> c2 = obj::greetInstance;

        c2.accept("Java");


        // 3. Instance Method Reference of Arbitrary Object
        // Syntax: ClassName::instanceMethod
        // Lambda: s -> s.toUpperCase()

        Function<String, String> f1 =
                String::toUpperCase;

        System.out.println(f1.apply("hello java"));


        // 4. Method Reference with Multiple Parameters
        // Lambda: (a, b) -> Integer.sum(a, b)

        BiFunction<Integer, Integer, Integer> f2 =
                Integer::sum;

        System.out.println(f2.apply(10, 20));


        // 5. Method Reference with Collection
        // Lambda: name -> System.out.println(name)

        List<String> names =
                Arrays.asList("Aman", "Rahul", "Jagjit");

        names.forEach(System.out::println);


        // =========================================
        // CONSTRUCTOR REFERENCE
        // =========================================

        // 1. No-Argument Constructor Reference
        // Syntax: ClassName::new
        // Lambda: () -> new Student()

        Supplier<Student> s1 = Student::new;

        Student student1 = s1.get();
        student1.display();


        // 2. Parameterized Constructor Reference
        // Syntax: ClassName::new
        // Lambda: name -> new Student(name)

        Function<String, Student> s2 = Student::new;

        Student student2 = s2.apply("Jagjit");
        student2.display();


        // 3. Constructor Reference with Stream API
        // Each name creates a new Student object
        // Lambda: name -> new Student(name)

        List<Student> students = names.stream()
                .map(Student::new)
                .toList();

        students.forEach(Student::display);
    }

    // Instance Method
    void greetInstance(String name) {
        System.out.println("Welcome " + name);
    }
}
