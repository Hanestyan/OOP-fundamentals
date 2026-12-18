public class Reguler implements Pengiriman{
    public String getNamaLayanan(){
        return "Reguler";
    }
    public boolean cekJangkauan(double jarak){
        return jarak <= 500;
    }
    public double hitungOngkir(double berat, double jarak){
        return (berat * 5000) + (jarak * 500);
    }
    public int estimasiHari(double jarak){
        int hari = (int) (jarak / 150);
        if (jarak % 150 > 0) {
            hari++; // Tambah 1 hari kalau ada sisa jarak
        }
        return (hari < 2) ? 2 : hari;
    }
    public void lacakPaket(String noResi){
        System.out.println("Melacak paket [" + noResi + "] via layanan " + getNamaLayanan() + ": Sedang dalam proses pengiriman.");
    }
}

