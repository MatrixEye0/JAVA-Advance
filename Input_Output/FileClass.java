import java.io.File;
import java.io.IOException;

// ============================================
// FILE CLASS
// ============================================

// 1. What is File class?
// File class represents the path of a file or directory.
//
// It does NOT read or write file content.
// It is mainly used to create, delete and
// get information about files and directories.
//
// 2. Important methods:
//
// createNewFile() -> Creates a new file
// mkdir()         -> Creates one directory
// mkdirs()        -> Creates nested directories
// exists()        -> Checks whether file exists
// getName()       -> Returns file name
// getPath()       -> Returns path
// getAbsolutePath()-> Returns absolute path
// isFile()        -> Checks regular file
// isDirectory()   -> Checks directory
// canRead()       -> Checks read permission
// canWrite()      -> Checks write permission
// length()        -> Returns file size in bytes
// delete()        -> Deletes file or empty directory
// list()          -> Returns directory names

public class FileClass {

    public static void main(String[] args) throws IOException {

        File file = new File("demo.txt");

        // Create file if it does not exist
        if (file.createNewFile()) {
            System.out.println("File created");
        } else {
            System.out.println("File already exists");
        }

        // Check file existence
        System.out.println(file.exists());

        // Get file name
        System.out.println(file.getName());

        // Get absolute path
        System.out.println(file.getAbsolutePath());

        // Check whether it is a file
        System.out.println(file.isFile());

        // Check whether it is a directory
        System.out.println(file.isDirectory());

        // Check read permission
        System.out.println(file.canRead());

        // Check write permission
        System.out.println(file.canWrite());

        // File size in bytes
        System.out.println(file.length());
    }
}