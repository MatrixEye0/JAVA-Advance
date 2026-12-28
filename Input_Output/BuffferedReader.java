import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

// ============================================
// BUFFEREDREADER
// ============================================

// 1. What is BufferedReader?
// BufferedReader reads text efficiently using a buffer.
//
// It avoids reading directly from the file
// for every single character.
//
// 2. Important methods:
//
// read()       -> Reads one character
// readLine()   -> Reads one complete line
// ready()      -> Checks whether stream is ready
// skip()       -> Skips characters
// lines()      -> Returns Stream<String>
// close()      -> Closes reader
//
// 3. readLine():
// Returns String.
// Returns null when EOF is reached.
//
// 4. Use case:
// Reading large text files line by line.

public class BufferedReaderr {

    public static void main(String[] args) {

        try (
            BufferedReader reader =
                new BufferedReader(new FileReader("buffer.txt"))
        ) {

            String line;

            // Read complete file line by line
            while ((line = reader.readLine()) != null) {

                System.out.println(line);
            }

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}