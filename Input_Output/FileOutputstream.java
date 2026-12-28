import java.io.FileOutputStream;
import java.io.IOException;

// ============================================
// FILEOUTPUTSTREAM
// ============================================

// 1. What is FileOutputStream?
// FileOutputStream writes raw bytes into a file.
//
// 2. Important methods:
//
// write()  -> Writes bytes
// flush()  -> Flushes output
// close()  -> Closes stream
//
// 3. Important constructors:
//
// new FileOutputStream("file.txt")
// Overwrites existing content.
//
// new FileOutputStream("file.txt", true)
// Appends content.
//
// 4. Use case:
// Writing images, PDFs and other binary data.

public class FileOutputStream {

    public static void main(String[] args) {

        String message = "Hello Java Byte Stream";

        try (
            FileOutputStream output =
                new FileOutputStream("output.txt")
        ) {

            // Convert String into bytes
            byte[] data = message.getBytes();

            // Write byte array
            output.write(data);

            System.out.println("Data written successfully");

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}