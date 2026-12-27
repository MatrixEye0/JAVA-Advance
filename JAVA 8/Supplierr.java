// Supplier is a functional interface that does not accept any input but returns a value.
// import java.util.function.Supplier;
//public interface Supplier<T> {
//   T get();
// }

import java.util.function.Supplier;

public class Supplierr {
    public static void main(String[] args) {

        Supplier<String> message =
            () -> "Welcome to Java";

        System.out.println(message.get());
    }
}