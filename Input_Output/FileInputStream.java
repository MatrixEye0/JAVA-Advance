import java.io.FileInputStream;
import java.io.IOException;

// ============================================
// FILEINPUTSTREAM
// ============================================

// 1. What is FileInputStream?
// FileInputStream reads raw bytes from a file.
//
// It is a byte stream.
//
// 2. Important methods:
//
// read()       -> Reads one byte
// read(byte[]) -> Reads multiple bytes
// available()  -> Estimates readable bytes without blocking
// skip()       -> Skips bytes
// close()      -> Closes stream
//
// 3. Use case:
// Reading images, PDFs, audio and binary files.

public class FileInputStream_Example {

    public static void main(String[] args) {

        try (
            FileInputStream input =
                new FileInputStream("demo.txt")
        ) {

            int data;

            // Read bytes one by one
            while ((data = input.read()) != -1) {

                System.out.print((char) data);
            }

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}