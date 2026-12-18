public class PemesananPengiriman {
    private Pengiriman layanan;
    private double berat;
    private double jarak;
    private String noResi;

    public PemesananPengiriman(double berat, double jarak, String noResi) {
        this.berat = berat;
        this.jarak = jarak;
        this.noResi = noResi; 
    }

    public void setLayanan(Pengiriman layanan) {
        this.layanan = layanan;
    }

    public void prosesPengiriman() {
        if (layanan == null) {
            System.out.println("Layanan pengiriman belum dipilih");
            return;
        }

        System.out.println("Detail Pengiriman (" + layanan.getNamaLayanan() + ")");
        if (!layanan.cekJangkauan(jarak)) {
            System.out.println("Maaf, jarak " + jarak + " km melebihi batas maksimal jangkauan layanan " + layanan.getNamaLayanan() + ".\n");
            return;
        }
        System.out.println("No. Resi      : " + noResi);
        System.out.println("Berat / Jarak : " + berat + " kg / " + jarak + " km");
        System.out.println("Total Ongkir  : Rp" + layanan.hitungOngkir(berat, jarak));
        System.out.println("Estimasi Tiba : " + layanan.estimasiHari(jarak) + " hari");
        layanan.lacakPaket(noResi);
        System.out.println();
    }
}