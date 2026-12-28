import java.io.*;

// ============================================
// TRANSIENT KEYWORD
// ============================================

// 1. What is transient?
// transient keyword prevents a non-static field
// from being serialized by default Java serialization.
//
// 2. Why use transient?
// To exclude sensitive or temporary fields.
//
// 3. Important points:
//
// static fields are not serialized as object state.
// transient fields are skipped during default serialization.
// Transient reference fields get default values after
// deserialization unless restored separately.
//
// int      -> 0
// boolean  -> false
// Object   -> null

class User implements Serializable {

    private static final long serialVersionUID = 1L;

    String username;

    transient String password;

    User(String username, String password) {

        this.username = username;

        this.password = password;
    }
}

public class Transient {

    public static void main(String[] args) {

        User user = new User("Jagjit", "secret123");

        // Serialize
        try (
            ObjectOutputStream output =
                new ObjectOutputStream(
                    new FileOutputStream("user.ser")
                )
        ) {

            output.writeObject(user);

        } catch (IOException e) {

            e.printStackTrace();
        }

        // Deserialize
        try (
            ObjectInputStream input =
                new ObjectInputStream(
                    new FileInputStream("user.ser")
                )
        ) {

            User result = (User) input.readObject();

            System.out.println(result.username);

            // null because password was transient
            System.out.println(result.password);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}