import java.util.*;

public class SetOperation {
    public static void main(String[] args) {

        Set<Integer> a = new HashSet<>(Arrays.asList(1, 2, 3, 4));

        Set<Integer> b = new HashSet<>(Arrays.asList(3, 4, 5, 6));

        // Union: A + B
        Set<Integer> union = new HashSet<>(a);
        union.addAll(b);

        // Intersection: Common elements
        Set<Integer> intersection = new HashSet<>(a);
        intersection.retainAll(b);

        // Difference: A - B
        Set<Integer> difference = new HashSet<>(a);
        difference.removeAll(b);

        System.out.println("Union: " + union);
        System.out.println("Intersection: " + intersection);
        System.out.println("Difference: " + difference);
    }
}