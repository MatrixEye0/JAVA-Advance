// A default method is a method inside an interface that has a predefined implementation using the default keyword.
// Pehle Java mein interface ke methods generally abstract hote the, yani implementing class ko unki implementation provide karni padti thi.
// Java 8 mein default methods introduce hue, jisse interface ke andar method ki implementation bhi de sakte hain.

// Yes! Implementing class default method ko override kar sakti hai.

//Suppose ek class two interfaces implement karti hai, aur dono mein same default method hai.
// Because Java cannot automatically decide whether to use A's or B's default method.
// Class must resolve this ambiguity by overriding the method.
// You can also explicitly call a particular interface's default implementation using:

// interface A {
//     default void show() {
//         System.out.println("Interface A");
//     }
// }
// interface B {
//     default void show() {
//         System.out.println("Interface B");
//     }
// }
// class Test implements A, B {
//     @Override
//     public void show() {
//         System.out.println("Test class");
//     }
// }
// A.super.show();

interface Payment {

    // Abstract method
    void pay();

    // Default method
    default void generateReceipt() {
        System.out.println("Payment receipt generated");
    }
}

class UPI implements Payment {

    @Override
    public void pay() {
        System.out.println("Payment through UPI");
    }
}

class CreditCard implements Payment {

    @Override
    public void pay() {
        System.out.println("Payment through Credit Card");
    }
}

public class Default {

    public static void main(String[] args) {

        Payment p = new UPI();

        p.pay();

        // Calling default method
        p.generateReceipt();
    }
}
