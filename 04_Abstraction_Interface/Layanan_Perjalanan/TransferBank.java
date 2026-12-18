public class TransferBank implements MetodePembayaran {
    @Override
    public void prosesPembayaran(double jumlah) {
        System.out.println("Memproses pembayaran sebesar Rp" + jumlah + " melalui Virtual Account Transfer Bank.");
    }

    @Override
    public String getNamaMetode() {
        return "Transfer Bank";
    }
}
