import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

// ============================================
// BUFFEREDWRITER
// ============================================

// 1. What is BufferedWriter?
// BufferedWriter writes text using an internal buffer.
//
// Instead of writing each character directly,
// it groups characters and writes them efficiently.
//
// 2. Why use BufferedWriter?
// Reduces frequent I/O operations.
// Improves performance for large text writes.
//
// 3. Important methods:
//
// write()     -> Writes data
// newLine()   -> Writes platform-specific line separator
// append()    -> Appends characters
// flush()     -> Forces buffered data to destination
// close()     -> Closes writer
//
// 4. Use case:
// Writing large text files and application logs.

public class BufferedWriterr {

    public static void main(String[] args) {

        try (
            BufferedWriter writer =
                new BufferedWriter(new FileWriter("buffer.txt"))
        ) {

            writer.write("Java BufferedWriter");

            // Move to next line
            writer.newLine();

            writer.write("Improves writing efficiency");

            writer.newLine();

            writer.write("Used for text files");

            // Force buffer contents to file
            writer.flush();

            System.out.println("File written successfully");

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}