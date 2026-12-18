public class Produk{
    private String namaProduk;
    private double harga;

    public Produk(String nama, double harga){
        this.namaProduk = nama;
        this.harga = harga;
    }

    public String getNama(){
        return namaProduk;
    }

    public double getHarga(){
        return harga;
    }

    public String getInfo(){
        return "Nama produk: " + namaProduk + "\nHarga produk: " + harga;
    }
}