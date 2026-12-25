package Collection;

import java.util.*;

public class Iteratorr {
    public static void main(String[] args) {

        List<Integer> list = new LinkedList<>(Arrays.asList(6,8,9,0,4,3,7,4,0,3));

        Iterator<Integer> iterator = list.iterator();

        while (iterator.hasNext()) {
            Integer i = iterator.next();
            System.out.println(i);
        }
    }
}
