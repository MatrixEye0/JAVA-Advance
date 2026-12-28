import java.io.*;

// ============================================
// SERIALIZATION
// ============================================

// 1. What is Serialization?
// Serialization converts an object into a byte stream.
//
// Object -> Byte Stream
//
// 2. What is Deserialization?
// Deserialization converts a byte stream back
// into an object.
//
// Byte Stream -> Object
//
// 3. Serializable interface:
// Class must implement Serializable
// to support default Java serialization.
//
// Serializable is a marker interface.
// It does not contain methods.
//
// 4. serialVersionUID:
// Used to identify the version of a serialized class.
//
// 5. Use case:
// Object persistence, legacy Java communication
// and certain caching scenarios.
//
// Note:
// Java native serialization has security and
// compatibility limitations. Avoid blindly
// deserializing untrusted data.

class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    int id;

    String name;

    Student(int id, String name) {

        this.id = id;

        this.name = name;
    }
}

public class Serialization {

    public static void main(String[] args) {

        // Serialization
        Student student = new Student(101, "Jagjit");

        try (
            ObjectOutputStream output =
                new ObjectOutputStream(
                    new FileOutputStream("student.ser")
                )
        ) {

            output.writeObject(student);

            System.out.println("Object serialized");

        } catch (IOException e) {

            e.printStackTrace();
        }

        // Deserialization
        try (
            ObjectInputStream input =
                new ObjectInputStream(
                    new FileInputStream("student.ser")
                )
        ) {

            Student s = (Student) input.readObject();

            System.out.println(s.id);

            System.out.println(s.name);

        } catch (IOException | ClassNotFoundException e) {

            e.printStackTrace();
        }
    }
}