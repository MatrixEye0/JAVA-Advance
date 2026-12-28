// ============================================
// JAVA I/O (INPUT / OUTPUT)
// ============================================

// 1. What is Java I/O?
// Java I/O is used to read data from a source
// and write data to a destination.
//
// Input  = Reading data
// Output = Writing data
//
// Examples:
// Keyboard -> Program (Input)
// Program -> Console (Output)
// File -> Program (Input)
// Program -> File (Output)

// 2. Java I/O package
// java.io package provides classes and interfaces
// for reading and writing data.
//
// Important classes:
// File
// FileReader
// FileWriter
// BufferedReader
// BufferedWriter
// FileInputStream
// FileOutputStream
// ObjectInputStream
// ObjectOutputStream

// 3. Types of I/O Streams
//
// A. Byte Stream
// - Works with 8-bit bytes.
// - Used for binary data.
// - Images, videos, PDFs, audio files.
//
// InputStream  -> Reading bytes
// OutputStream -> Writing bytes
//
// B. Character Stream
// - Works with characters.
// - Used for text data.
// - TXT, CSV, source code files.
//
// Reader -> Reading characters
// Writer -> Writing characters

public class Introduction {

    public static void main(String[] args) {

        System.out.println("Java I/O Introduction");

        System.out.println("Input = Reading data");

        System.out.println("Output = Writing data");
    }
}