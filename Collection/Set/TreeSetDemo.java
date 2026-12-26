// TreeSet implements NavigableSet. It stores unique elements in sorted order.

import java.util.*;

public class TreeSetDemo {
    public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>();

        set.add(50);
        set.add(10);
        set.add(40);
        set.add(20);
        set.add(10);

        System.out.println(set);
    }
}