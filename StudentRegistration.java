// File: StudentRegistration.java
// Class utama yang mengelola logika pendaftaran mahasiswa UNPRI

public class StudentRegistration {

    public void register(String nama, int umur) throws InvalidNameException, InvalidAgeException {

        // BOM #1 — MELEDAK jika nama kosong
        // Alasan: Sistem tidak bisa mendaftarkan mahasiswa tanpa identitas nama.
        // Jika nama.isEmpty() bernilai true, berarti string kosong ("") dikirim,
        // sehingga kita WAJIB menghentikan proses dan melempar InvalidNameException.
        if (nama.isEmpty()) {
            throw new InvalidNameException("Nama tidak boleh kosong!"); // throw → bom dilempar ke pemanggil
        }

        // BOM #2 — MELEDAK jika umur di luar rentang 16–60
        // Alasan: Universitas UNPRI hanya menerima calon mahasiswa berumur 16 s/d 60 tahun.
        // Jika umur < 16 (terlalu muda) atau umur > 60 (terlalu tua),
        // proses pendaftaran harus dihentikan dengan melempar InvalidAgeException.
        if (umur < 16 || umur > 60) {
            throw new InvalidAgeException("Umur tidak memenuhi syarat Universitas!"); // throw → bom dilempar ke pemanggil
        }

        // Jika kedua validasi lolos, pendaftaran dianggap berhasil
        System.out.println("Pendaftaran Mahasiswa " + nama + " Berhasil!");
    }
}
