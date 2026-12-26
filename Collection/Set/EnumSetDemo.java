import java.util.*;

enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY
}

public class EnumSetDemo {
    public static void main(String[] args) {

        EnumSet<Day> days =
                EnumSet.of(Day.MONDAY, Day.FRIDAY);

        System.out.println(days);
    }
}