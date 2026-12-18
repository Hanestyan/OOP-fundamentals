public class Pesanan{
    private Pelanggan pelanggan;
    private Produk[] keranjang;
    private int jumlahItem;

    public Pesanan(Pelanggan pelanggan, int kapasitas){
        this.pelanggan = pelanggan;
        this.keranjang = new Produk[kapasitas];
        this.jumlahItem = 0;
    }
     
     public void tambahProduk(Produk p){
        if (jumlahItem < keranjang.length) {
            keranjang[jumlahItem] = p;
            jumlahItem++;
            System.out.println("Produk " + p.getNama() + " berhasil ditambahkan ke keranjang\n" + p.getInfo());
        } else {
            System.out.println("Keranjang penuh. Tidak dapat menambahkan produk.");
        }
    }
    
    public double hitungTotalHarga(){
        double total = 0;
        for (int i = 0; i < jumlahItem; i++) {
            total += keranjang[i].getHarga();
        }
        return total;
    }
}