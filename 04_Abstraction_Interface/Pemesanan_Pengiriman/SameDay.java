public class SameDay implements Pengiriman{
    public String getNamaLayanan(){
        return "SameDay";
    }
    public boolean cekJangkauan(double jarak){
        return jarak <= 20;
    }
    public double hitungOngkir(double berat, double jarak){
        return (berat * 12000) + (jarak * 1000);
    }
    public int estimasiHari(double jarak){
        return 1;
    }
    public void lacakPaket(String noResi){
        System.out.println("Melacak paket [" + noResi + "] via layanan " + getNamaLayanan() + ": Sedang dalam proses pengiriman.");
    }
}