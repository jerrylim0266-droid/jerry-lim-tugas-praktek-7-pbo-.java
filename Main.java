// File: Main.java
// Class pengujian sistem pendaftaran mahasiswa UNPRI
// Menguji 3 skenario: sukses, nama kosong, dan umur di bawah 16

public class Main {

    public static void main(String[] args) {

        StudentRegistration sistem = new StudentRegistration();

        // ======================================================
        // UJI COBA 1: Pendaftaran SUKSES
        // Nama valid dan umur memenuhi syarat → tidak ada exception
        // ======================================================
        System.out.println("=== Uji Coba 1: Pendaftaran Normal ===");
        try {
            sistem.register("Budi Santoso", 20);

        } catch (InvalidNameException e) {
            // Menangkap exception jika nama tidak valid
            System.out.println("[ERROR NAMA] " + e.getMessage());

        } catch (InvalidAgeException e) {
            // Menangkap exception jika umur tidak valid
            System.out.println("[ERROR UMUR] " + e.getMessage());
        }

        // ======================================================
        // UJI COBA 2: Nama KOSONG
        // throw InvalidNameException akan meledak di dalam register()
        // karena string "" dikirim sebagai nama
        // ======================================================
        System.out.println("\n=== Uji Coba 2: Nama Kosong ===");
        try {
            sistem.register("", 22); // nama kosong → bom InvalidNameException meledak

        } catch (InvalidNameException e) {
            // Bom InvalidNameException berhasil ditangkap di sini
            System.out.println("[ERROR NAMA] " + e.getMessage());

        } catch (InvalidAgeException e) {
            // Blok ini tidak akan terpicu pada uji coba ini
            System.out.println("[ERROR UMUR] " + e.getMessage());
        }

        // ======================================================
        // UJI COBA 3: Umur DI BAWAH 16
        // throw InvalidAgeException akan meledak di dalam register()
        // karena umur 14 < 16 (tidak memenuhi syarat minimum)
        // ======================================================
        System.out.println("\n=== Uji Coba 3: Umur di Bawah 16 ===");
        try {
            sistem.register("Ani Rahayu", 14); // umur 14 < 16 → bom InvalidAgeException meledak

        } catch (InvalidNameException e) {
            // Blok ini tidak akan terpicu pada uji coba ini
            System.out.println("[ERROR NAMA] " + e.getMessage());

        } catch (InvalidAgeException e) {
            // Bom InvalidAgeException berhasil ditangkap di sini
            System.out.println("[ERROR UMUR] " + e.getMessage());
        }
    }
}
