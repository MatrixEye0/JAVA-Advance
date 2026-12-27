// jab tum class ka object banate ho, toh us object ke instance variables aur methods hote hain.
// Lekin static members class se belong karte hain, object se nahi. Isliye unhe object create kiye bina access kar sakte ho.

// A static method in a Java interface is a method that belongs to the interface itself, not to the implementing class or its objects.
// Interface ke andar static method bana sakte hain, jisme complete implementation hoti hai. Is method ko directly interface ke name se call karte hain.

interface Payment {

    // Abstract method
    void pay();

    // Static method
    static void validateTransaction() {
        System.out.println("Transaction validated");
    }
}

class UPI implements Payment {

    @Override
    public void pay() {
        System.out.println("Payment through UPI");
    }
}

public class Static {

    public static void main(String[] args) {

        UPI obj = new UPI();

        obj.pay();

        // Calling static interface method agar interface ke nam ke bine call karte hain toh error aayega. 
        // obj se bhi call nhi hoga kyoki ye interface implement karta hai par usli static method nhi .
        // Static methods are not inherited by implementing classes.
        // Static methods cannot be overridden.
        // Static methods can have a body.
        // Static methods can access only interface static members directly.

        // . Can static methods access default methods directly?
        //   No, because default methods are instance methods.

        Payment.validateTransaction();
    }
}