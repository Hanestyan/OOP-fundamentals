public class Pelanggan{
    private String idPelanggan;
    private String nama;

    public Pelanggan(String id, String nama){
        this.idPelanggan = id;
        this.nama = nama;
    }

    public String getNama(){
        return nama;
    }
}