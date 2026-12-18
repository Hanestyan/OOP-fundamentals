public class PaketTransportasi extends LayananPemesanan {
    private double jarakKm;
    private double tarifPerKm;

    public PaketTransportasi(String kodeBooking, String namaPelanggan, double jarakKm, double tarifPerKm) {
        super(kodeBooking, namaPelanggan);
        this.jarakKm = jarakKm;
        this.tarifPerKm = tarifPerKm;
    }

    @Override
    protected double hitungBiaya() {
        return jarakKm * tarifPerKm;
    }

    @Override
    protected void prosesLayanan() {
        System.out.println("2. Menjadwalkan armada kendaraan dan pengemudi untuk rute sejauh " + jarakKm + " km.");
    }
}