// Lambda expression directly kisi bhi normal interface ke saath use nahi kar sakte.
// It requires a Functional Interface.
// Lambda expression reduces the boilerplate code required to implement a functional interface.

interface Greeting {
    void sayHello();
}

public class Lambda {
    public static void main(String[] args) {

        Greeting obj = () -> {
            System.out.println("Hello Jagjit");
        };

        obj.sayHello();
    }
}

// Can access local variable Yes. Lambda expressions can access local variables declared outside the lambda,
//  but those variables must be final or effectively final.
// Variable par final keyword nahi lagaya, lekin uski value kabhi change bhi nahi ki. 
// Toh Java usko effectively final maanta hai.