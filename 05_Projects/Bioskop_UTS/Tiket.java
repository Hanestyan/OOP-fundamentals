public class Tiket extends Produk{
    private String nomorKursi;
    private Jadwal jadwal;

    public Tiket(double harga, String noKursi, Jadwal jadwal){
        super("Tiket", harga);
        this.nomorKursi = noKursi;
        this.jadwal = jadwal;
    }
    @Override 
    public String getInfo(){
        return super.getInfo() + " \nNomor kursi: " + nomorKursi + " \nJadwal: " + jadwal.getInfoJadwal();
    }
}