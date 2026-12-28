import java.nio.file.*;
import java.io.IOException;

// ============================================
// JAVA NIO
// ============================================

// 1. What is NIO?
// NIO = New Input/Output.
//
// Introduced in Java 1.4.
// Modern file APIs are available in java.nio.file.
//
// 2. Important classes:
//
// Path  -> Represents file or directory path.
// Paths -> Utility class for creating Path.
// Files -> Provides file operations.
//
// 3. Important methods:
//
// Path.of()          -> Creates a Path
// Files.exists()     -> Checks existence
// Files.createFile() -> Creates file
// Files.createDirectory() -> Creates directory
// Files.createDirectories() -> Creates nested directories
// Files.writeString() -> Writes text
// Files.readString()  -> Reads complete text
// Files.copy()       -> Copies files
// Files.move()       -> Moves files
// Files.delete()     -> Deletes files
//
// 4. Use case:
// Modern file handling and filesystem operations.

public class NIO_Example {

    public static void main(String[] args) {

        Path path = Path.of("nio.txt");

        try {

            // Create file if it does not exist
            if (Files.notExists(path)) {

                Files.createFile(path);
            }

            // Write text
            Files.writeString(path, "Learning Java NIO");

            // Read complete text
            String data = Files.readString(path);

            System.out.println(data);

            // Get absolute path
            System.out.println(path.toAbsolutePath());

            // Check existence
            System.out.println(Files.exists(path));

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}