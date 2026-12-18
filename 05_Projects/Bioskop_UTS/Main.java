public class Main {
    public static void main(String[] args) {
        // 1. Persiapan Data Master (Film, Studio, Jadwal, Pelanggan, Kasir)
        Film film1 = new Film("Spider-Man: No Way Home", 148);
        Studio studio1 = new Studio(1, 50);
        Jadwal jadwal1 = new Jadwal("19:00 WIB", film1, studio1);
        
        Pelanggan pelanggan1 = new Pelanggan("P001", "Lugas");
        Kasir kasir1 = new Kasir("K01", "Siti");

        System.out.println("=== SISTEM BIOSKOP 212 ===");
        kasir1.layaniPesanan();
        System.out.println("Pelanggan " + pelanggan1.getNama() + " mulai memesan...\n");

        // 2. Inisialisasi Pesanan (Syarat Array of Object: kapasitas keranjang 3)
        Pesanan pesananLugas = new Pesanan(pelanggan1, 3);

        // 3. Membuat Objek yang akan dibeli
        // Tiket adalah Subclass dari Produk
        Tiket tiketNonton = new Tiket(50000.0, "C12", jadwal1); 
        // Popcorn & Cola adalah objek asli Produk (F&B)
        Produk popcorn = new Produk("Popcorn Caramel", 35000.0);
        Produk cola = new Produk("Coca Cola Dingin", 15000.0);

        // 4. Memasukkan ke Keranjang (PEMBUKTIAN POLYMORPHISM!)
        // Tiket, Popcorn, dan Cola bisa masuk ke dalam array yang sama (Produk[])
        pesananLugas.tambahProduk(tiketNonton);
        pesananLugas.tambahProduk(popcorn);
        pesananLugas.tambahProduk(cola);

        // 5. Proses Pembayaran dan Cetak Struk
        System.out.println("\n--- STRUK PEMBAYARAN ---");
        Pembayaran transaksi1 = new Pembayaran(pesananLugas, kasir1);
        
        // Bikin promo diskon 10%
        Promo promoPelajar = new Promo("MAHASISWA10", 10.0);
        transaksi1.terapkanPromo(promoPelajar);
        
        // Cetak totalan akhirnya
        System.out.println("------------------------");
        transaksi1.cetakStruk();
    }
}