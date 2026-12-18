public class EWallet implements MetodePembayaran {
    @Override
    public void prosesPembayaran(double jumlah) {
        System.out.println("Memproses pembayaran sebesar Rp" + jumlah + " melalui saldo E-Wallet (OVO/GoPay/DANA).");
    }

    @Override
    public String getNamaMetode() {
        return "E-Wallet";
    }
}