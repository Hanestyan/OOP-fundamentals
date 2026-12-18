public class TestLogin {
    public static void main(String arguments[]) {
        
        // 1. MAHASISWA: Karena setter dihapus, masukkan data langsung saat membuat objek
        // Format urutan: id, phone, username, password, kelas
        Mahasiswa fadilah = new Mahasiswa("", "083853501388", "fadilah", "123456", "D4 IT B");
        
        boolean result = fadilah.login("083853501388", "123456");
        
        // Penulisan Ternary yang benar di Java
        System.out.println(result ? "Login Mahasiswa berhasil" : "Login Mahasiswa gagal");

        // 2. DOSEN: Gunakan constructor yang kamu buat (username, password, key)
        Dosen fahrul = new Dosen("fahrul", "123456", "19990129");
        
        result = fahrul.login("fahrul", "123456", "19990129");
        
        System.out.println(result ? "Login Dosen berhasil" : "Login Dosen gagal");
    }
}