// ============================================
// BYTE STREAM
// ============================================

// 1. What is Byte Stream?
// Byte Stream is used to read and write raw bytes.
//
// It is suitable for binary data.
//
// Examples:
// Images
// Videos
// Audio
// PDF
// ZIP files
//
// 2. Main abstract classes:
//
// InputStream
// -> Used to read bytes.
//
// OutputStream
// -> Used to write bytes.
//
// 3. Important subclasses:
//
// FileInputStream
// FileOutputStream
// BufferedInputStream
// BufferedOutputStream
// DataInputStream
// DataOutputStream
// ObjectInputStream
// ObjectOutputStream
//
// 4. Byte Stream vs Character Stream:
//
// Byte Stream:
// Works with bytes.
//
// Character Stream:
// Works with text characters.

public class ByteStream {

    public static void main(String[] args) {

        System.out.println("Byte Stream handles binary data");

        System.out.println("Character Stream handles text data");
    }
} 
