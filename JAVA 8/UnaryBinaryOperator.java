// int chaiye aur int dega to do bar likhne ki jagha unary operator se ek bar likho ye wahi input lega or OP dega -> function <T, T> ko extend karta hai 
// binary operator do input lega aur OP dega same data type ke -> extend Bifunction
import java.util.function.*;
public class UnaryBinaryOperator {
    public static void main(String[] args) {

        // UnaryOperator
        UnaryOperator<Integer> square = x -> x * x;
        System.out.println("Square of 5: " + square.apply(5));

        // BinaryOperator
        BinaryOperator<Integer> add = (x, y) -> x + y;
        System.out.println("Sum of 10 and 20: " + add.apply(10, 20));
    }
}
