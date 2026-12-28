import java.io.*;

// ============================================
// TRY WITH RESOURCES
// ============================================

// 1. What is try-with-resources?
// Introduced in Java 7.
//
// It automatically closes resources after
// execution of the try block.
//
// 2. Why use it?
// Avoids resource leaks.
// Reduces manual close() calls.
// Makes code cleaner.
//
// 3. AutoCloseable:
// Resources used in try-with-resources
// must implement AutoCloseable.
//
// Close happens automatically even if an exception occurs.
//
// 4. Common resources:
//
// FileReader
// FileWriter
// BufferedReader
// BufferedWriter
// InputStream
// OutputStream
// JDBC Connection
// Statement
// ResultSet

public class TryWithResources_Example {

    public static void main(String[] args) {

        try (
            BufferedReader reader =
                new BufferedReader(
                    new FileReader("demo.txt")
                )
        ) {

            String line;

            while ((line = reader.readLine()) != null) {

                System.out.println(line);
            }

        } catch (IOException e) {

            e.printStackTrace();
        }

        // Reader automatically closed.
    }
}