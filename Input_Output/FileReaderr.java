import java.io.FileReader;
import java.io.IOException;

// ============================================
// FILEREADER
// ============================================

// 1. What is FileReader?
// FileReader reads character data from a file.
//
// It is a character stream.
//
// 2. Important methods:
//
// read() -> Reads one character and returns its integer value.
// read(char[]) -> Reads multiple characters.
// close() -> Closes the reader.
//
// 3. Important concept:
//
// read() returns -1 when the end of file is reached.
//
// 4. Use case:
// Reading TXT, CSV and other text files.

public class FileReader_Example {

    public static void main(String[] args) {

        try (FileReader reader = new FileReader("demo.txt")) {

            int data;

            // Read characters one by one
            while ((data = reader.read()) != -1) {

                // Convert integer into character
                System.out.print((char) data);
            }

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}