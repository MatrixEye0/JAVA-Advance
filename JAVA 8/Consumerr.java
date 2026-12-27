// Consumer is a functional interface that accepts one input and performs an operation without returning any result.
// import java.util.function.Consumer;
// public interface Consumer<T> {
//     void accept(T t);
// } - T = Input data type. - accept() = Performs an operation. - Return type = void.

// BiConsumer is a functional interface that accepts two input arguments and performs an operation without returning any result.

import java.util.function.Consumer;

public class Consumerr {
    public static void main(String[] args) {

        Consumer<String> printName =
            name -> System.out.println(name);

        printName.accept("Jagjit");
        printName.accept("Rahul");
    }
}