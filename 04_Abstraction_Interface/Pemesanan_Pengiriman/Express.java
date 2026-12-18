public class Express implements Pengiriman{
    public String getNamaLayanan(){
        return "Express";
    }
    public boolean cekJangkauan(double jarak){
        return jarak <= 100;
    }
    public double hitungOngkir(double berat, double jarak){
        return (berat * 8000) + (jarak * 750);
    }
    public int estimasiHari(double jarak){
        int hari = (int) (jarak / 300);
        if (jarak % 300 > 0) {
            hari++; // Tambah 1 hari kalau ada sisa jarak
        }
        return (hari < 2) ? 2 : hari;
    }
    public void lacakPaket(String noResi){
        System.out.println("Melacak paket [" + noResi + "] via layanan " + getNamaLayanan() + ": Sedang dalam proses pengiriman.");
    }
}