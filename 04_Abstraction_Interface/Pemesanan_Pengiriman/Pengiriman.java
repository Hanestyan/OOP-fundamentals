public interface Pengiriman{
    public String getNamaLayanan();

    public boolean cekJangkauan(double jarak);

    public double hitungOngkir(double berat, double jarak);

    public int estimasiHari(double jarak);

    public void lacakPaket(String noResi);
}