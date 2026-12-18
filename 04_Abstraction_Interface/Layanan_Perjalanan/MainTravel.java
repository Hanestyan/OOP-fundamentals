public class MainTravel {
    public static void main(String[] args) {
        // transfer bank
        LayananPemesanan wisata = new PaketWisata("WST-001", "Lugas", 4, 350000);
        wisata.setPembayaran(new TransferBank());
        wisata.prosesTransaksi();

        // e wallet
        LayananPemesanan transport1 = new PaketTransportasi("TRP-002", "Madya", 25.0, 6000);
        transport1.setPembayaran(new EWallet());
        transport1.prosesTransaksi();

        // QRIS
        LayananPemesanan transport2 = new PaketTransportasi("TRP-003", "Hanestyan", 12.5, 6000);
        transport2.setPembayaran(new QRIS());
        transport2.prosesTransaksi();
    }
}