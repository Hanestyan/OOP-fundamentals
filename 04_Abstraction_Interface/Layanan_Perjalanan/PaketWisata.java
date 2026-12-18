public class PaketWisata extends LayananPemesanan {
    private int jumlahPeserta;
    private double hargaPerOrang;

    public PaketWisata(String kodeBooking, String namaPelanggan, int jumlahPeserta, double hargaPerOrang) {
        super(kodeBooking, namaPelanggan);
        this.jumlahPeserta = jumlahPeserta;
        this.hargaPerOrang = hargaPerOrang;
    }

    @Override
    protected double hitungBiaya() {
        return jumlahPeserta * hargaPerOrang;
    }

    @Override
    protected void prosesLayanan() {
        System.out.println("2. Menyiapkan itinerary, tiket masuk objek wisata, dan pemandu untuk " + jumlahPeserta + " peserta.");
    }
}