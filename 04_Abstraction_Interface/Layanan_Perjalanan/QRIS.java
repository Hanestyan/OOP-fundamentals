public class QRIS implements MetodePembayaran {
    @Override
    public void prosesPembayaran(double jumlah) {
        System.out.println("Membuat kode QRIS dinamis untuk pembayaran sebesar Rp" + jumlah + ".");
    }

    @Override
    public String getNamaMetode() {
        return "QRIS";
    }
}