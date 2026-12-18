public class Kasir{
    private String idKasir;
    private String nama;

    public Kasir(String id, String nama){
        this.idKasir = id;
        this.nama = nama;
    }

    public void layaniPesanan(){
        System.out.println("Kasir " + nama + " sedang melayani pesanan.");
    }
}
