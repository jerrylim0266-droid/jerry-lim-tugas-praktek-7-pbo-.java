// File: InvalidAgeException.java
// Custom Exception untuk menangani kesalahan input umur mahasiswa

public class InvalidAgeException extends Exception {

    // Constructor menerima pesan error dan meneruskannya ke parent class (Exception)
    public InvalidAgeException(String message) {
        super(message);
    }
}
