import java.io.FileWriter;
import java.io.IOException;

// ============================================
// FILEWRITER
// ============================================

// 1. What is FileWriter?
// FileWriter is used to write character data
// into a file.
//
// It belongs to java.io package.
//
// It is a character stream.
//
// 2. Important methods:
//
// write()  -> Writes characters
// append() -> Appends characters
// flush()  -> Forces buffered data to destination
// close()  -> Closes the writer
//
// 3. Important concept:
//
// new FileWriter("demo.txt")
// Default behavior: Existing content gets overwritten.
//
// new FileWriter("demo.txt", true)
// Append mode: Existing content remains.
//
// 4. Use case:
// Writing text, logs, reports and configuration files.

public class FileWriterr {

    public static void main(String[] args) {

        // try-with-resources automatically closes writer
        try (FileWriter writer = new FileWriter("demo.txt")) {

            // Write string
            writer.write("Hello Java\n");

            // Write another line
            writer.write("Learning Java I/O\n");

            // Append characters
            writer.append("FileWriter Example");

            // Force pending output to destination
            writer.flush();

            System.out.println("Data written successfully");

        } catch (IOException e) {

            e.printStackTrace();
        }

        // Append mode example
        try (FileWriter writer = new FileWriter("demo.txt", true)) {

            writer.write("\nThis line is appended");

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}