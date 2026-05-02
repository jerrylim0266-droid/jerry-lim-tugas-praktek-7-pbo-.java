// File: InvalidNameException.java
// Custom Exception untuk menangani kesalahan input nama mahasiswa

public class InvalidNameException extends Exception {

    // Constructor menerima pesan error dan meneruskannya ke parent class (Exception)
    public InvalidNameException(String message) {
        super(message);
    }
}
