import java.io.*;
// ============================================================
// JAVA EXCEPTION HANDLING - COMPLETE NOTES
// ============================================================

// Exception Handling Java ka mechanism hai jo runtime errors
// ko handle karta hai, taaki program suddenly terminate na ho.

// Example:
// 10 / 0 karne par ArithmeticException aayega.
// Exception handling se hum is error ko handle kar sakte hain.


// ============================================================
// 1. EXCEPTION HIERARCHY
// ============================================================

//                    Throwable
//                       |
//             ---------------------
//             |                   |
//           Error              Exception
//                                 |
//                    -------------------------
//                    |                       |
//             Checked Exception       RuntimeException
//                                            |
//                                      Unchecked Exception

// Throwable Java ki root class hai for errors and exceptions.

// Error:
// Serious problems jo generally application handle nahi karti.
// Example: OutOfMemoryError, StackOverflowError.

// Exception:
// Problems jo application handle kar sakti hai.
// Example: IOException, SQLException.

// Checked Exception:
// Compile-time par compiler check karta hai.
// Example: IOException, SQLException, ClassNotFoundException.

// Unchecked Exception:
// Runtime par occur hoti hain.
// Example: ArithmeticException, NullPointerException,
// ArrayIndexOutOfBoundsException.


// ============================================================
// 2. TRY AND CATCH
// ============================================================

// try block mein risky code likhte hain.
// catch block exception ko handle karta hai.

// Agar try block mein exception aata hai,
// control matching catch block mein chala jata hai.

class TryCatchExample {

    static void divide() {

        try {
            int result = 10 / 0;
            System.out.println(result);
        }

        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }

        System.out.println("Program continues...");
    }
}


// ============================================================
// 3. MULTIPLE CATCH BLOCKS
// ============================================================

// Ek try block ke saath multiple catch blocks use kar sakte hain.
// Different exceptions ko separately handle karne ke liye.

// Specific exception ko general exception se pehle likhna chahiye.

class MultipleCatchExample {

    static void execute() {

        try {
            int[] arr = {10, 20, 30};

            System.out.println(arr[5]);

        }

        catch (ArithmeticException e) {
            System.out.println("Arithmetic error");
        }

        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index");
        }

        catch (Exception e) {
            System.out.println("Some other exception occurred");
        }
    }
}


// ============================================================
// 4. MULTI-CATCH
// ============================================================

// Java 7 mein multi-catch introduce hua tha.
// Multiple exception types ko ek hi catch block mein handle kar sakte hain.

// Syntax:
// catch (Exception1 | Exception2 e)

// Multi-catch mein related exceptions ko use nahi kar sakte
// agar ek exception doosre ka subclass ho.

class MultiCatchExample {

    static void execute() {

        try {
            int[] arr = {10, 20, 30};
            System.out.println(arr[5]);
        }

        catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}


// ============================================================
// 5. FINALLY BLOCK
// ============================================================

// finally block generally execute hota hai,
// chahe exception aaye ya na aaye.

// Mostly resource cleanup ke liye use hota hai.
// Example: closing files, database connections.

// Note:
// System.exit() ya JVM crash jaisi situations mein finally
// execute hona guaranteed nahi hai.

class FinallyExample {

    static void execute() {

        try {
            int result = 10 / 2;
            System.out.println(result);
        }

        catch (ArithmeticException e) {
            System.out.println("Arithmetic error");
        }

        finally {
            System.out.println("Finally block executed");
        }
    }
}


// ============================================================
// 6. THROW KEYWORD
// ============================================================

// throw keyword ka use manually exception throw karne ke liye hota hai.

// Syntax:
// throw new ExceptionClass("Message");

// throw ek exception object ko explicitly throw karta hai.

// Example:
// Agar age 18 se kam hai, toh manually exception throw karenge.

class ThrowExample {

    static void checkAge(int age) {

        if (age < 18) {

            throw new IllegalArgumentException(
                "Age must be 18 or above"
            );
        }

        System.out.println("Eligible for voting");
    }
}


// ============================================================
// 7. THROWS KEYWORD
// ============================================================

// throws keyword method declaration mein use hota hai.
// Ye batata hai ki method kaun-si exception propagate kar sakta hai.

// throws khud exception throw nahi karta.
// Ye caller ko exception handle ya further declare karne deta hai.

// Mostly checked exceptions ke saath use hota hai.

class ThrowsExample {

    static void readFile() throws IOException {

        FileReader file = new FileReader("data.txt");

        file.close();
    }

    static void execute() {

        try {
            readFile();
        }

        catch (IOException e) {
            System.out.println("File handling error: " + e.getMessage());
        }
    }
}


// ============================================================
// 8. THROW VS THROWS
// ============================================================

// throw:
// - Explicitly exception throw karta hai.
// - Method ya block ke andar use hota hai.
// - Ek statement mein ek exception object throw hota hai.

// throws:
// - Method declaration mein use hota hai.
// - Exceptions declare karta hai.
// - Multiple exceptions declare kar sakte hain.

// Example:
// throw new IOException("Error");

// void readFile() throws IOException


// ============================================================
// 9. CUSTOM EXCEPTION - CHECKED
// ============================================================

// Custom Exception ka matlab apni exception class banana.

// Jab Java ki predefined exceptions business requirement
// ko properly represent nahi karti, tab custom exception banate hain.

// Checked custom exception banane ke liye Exception extend karte hain.

class InsufficientBalanceException extends Exception {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class BankAccount {

    private double balance = 5000;

    void withdraw(double amount)
            throws InsufficientBalanceException {

        if (amount > balance) {

            throw new InsufficientBalanceException(
                "Insufficient account balance"
            );
        }

        balance -= amount;

        System.out.println("Withdrawal successful");
        System.out.println("Remaining balance: " + balance);
    }
}


// ============================================================
// 10. CUSTOM EXCEPTION - UNCHECKED
// ============================================================

// Unchecked custom exception banane ke liye
// RuntimeException ko extend karte hain.

// Isko caller ke liye catch ya declare karna compulsory nahi hota.

class InvalidAgeException extends RuntimeException {

    public InvalidAgeException(String message) {
        super(message);
    }
}

class Registration {

    static void register(int age) {

        if (age < 18) {

            throw new InvalidAgeException(
                "Registration requires minimum age of 18"
            );
        }

        System.out.println("Registration successful");
    }
}


// ============================================================
// 11. TRY-WITH-RESOURCES
// ============================================================

// Java 7 mein try-with-resources introduce hua tha.

// Resources automatically close ho jaate hain.
// Resource ko AutoCloseable implement karna chahiye.

// Example: FileReader, BufferedReader, JDBC Connection.

class TryWithResourcesExample {

    static void readFile() {

        try (
            FileReader file = new FileReader("data.txt");
            BufferedReader reader = new BufferedReader(file)
        ) {

            System.out.println(reader.readLine());

        }

        catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}


// ============================================================
// 12. EXCEPTION PROPAGATION
// ============================================================

// Jab ek method exception handle nahi karta,
// toh exception calling method tak propagate ho sakta hai.

// Agar koi method exception handle nahi karta,
// toh woh JVM tak pahunch sakta hai.

// Example:
// method3() -> method2() -> method1() -> main()

class PropagationExample {

    static void method3() {
        int result = 10 / 0;
    }

    static void method2() {
        method3();
    }

    static void method1() {
        try {
            method2();
        }

        catch (ArithmeticException e) {
            System.out.println("Exception handled in method1");
        }
    }
}


// ============================================================
// 13. MAIN METHOD
// ============================================================

// Java file name: ExceptionHandlingNotes.java

public class ExceptionHandligNotes {

    public static void main(String[] args) {

        // 1. Try-Catch
        TryCatchExample.divide();

        // 2. Multiple Catch
        MultipleCatchExample.execute();

        // 3. Multi-Catch
        MultiCatchExample.execute();

        // 4. Finally
        FinallyExample.execute();

        // 5. Throw
        try {
            ThrowExample.checkAge(16);
        }

        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // 6. Throws
        ThrowsExample.execute();

        // 7. Checked Custom Exception
        BankAccount account = new BankAccount();

        try {
            account.withdraw(7000);
        }

        catch (InsufficientBalanceException e) {
            System.out.println("Bank Error: " + e.getMessage());
        }

        // 8. Unchecked Custom Exception
        try {
            Registration.register(15);
        }

        catch (InvalidAgeException e) {
            System.out.println("Registration Error: " + e.getMessage());
        }

        // 9. Exception Propagation
        PropagationExample.method1();

        // 10. Try-With-Resources
        TryWithResourcesExample.readFile();
    }
}
