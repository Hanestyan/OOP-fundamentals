public abstract class LayananPemesanan {
    protected String kodeBooking;
    protected String namaPelanggan;
    protected MetodePembayaran pembayaran;

    public LayananPemesanan(String kodeBooking, String namaPelanggan) {
        this.kodeBooking = kodeBooking;
        this.namaPelanggan = namaPelanggan;
    }

    public void setPembayaran(MetodePembayaran pembayaran) {
        this.pembayaran = pembayaran;
    }

    // Template method untuk urutan proses pemesanan
    public void prosesTransaksi() {
        System.out.println("Memulai Transaksi [" + kodeBooking + "]");
        if (!validasiPemesanan()) {
            System.out.println("Pemesanan gagal: Data pelanggan atau metode pembayaran belum lengkap.\n");
            return;
        }

        double totalBiaya = hitungBiaya();
        prosesLayanan();
        pembayaran.prosesPembayaran(totalBiaya);
        buatBuktiTransaksi(totalBiaya);
        System.out.println();
    }

    protected boolean validasiPemesanan() {
        System.out.println("1. Memvalidasi data pemesanan atas nama " + namaPelanggan + "...");
        if (namaPelanggan != null && !namaPelanggan.isEmpty() && pembayaran != null) {
            return true;
        } else {
            return false; 
        }
    }

    protected abstract double hitungBiaya();
    protected abstract void prosesLayanan();

    protected void buatBuktiTransaksi(double totalBiaya) {
        System.out.println("4. Bukti Transaksi -> Kode: " + kodeBooking + " | Pemesan: " + namaPelanggan +
                           " | Metode: " + pembayaran.getNamaMetode() + " | Total: Rp" + totalBiaya + " [LUNAS]");
    }
}