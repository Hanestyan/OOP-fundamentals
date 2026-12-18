public class Film{
    private String judul;
    private int durasi;

    public Film(String judul, int durasi) {
        this.judul = judul;
        this.durasi = durasi;
    }

    public String getJudul() {
        return judul;
    }

    public int getDurasi() {
        return durasi;
    }
}

public class Studio{
    private int nomorStudio;
    private int kapasitas;

    public Studio(int nomor, int kapasitas){
        this.nomorStudio = nomor;
        this.kapasitas = kapasitas;
    }

    public int getNomor(){
        return nomorStudio;
    }

    public int getKapasitas(){
        return kapasitas;
    }
}

public class Jadwal{
    private String jamTayang;
    private Film film;
    private Studio studio;

    public Jadwal(String jam, Film film, Studio studio){
        this.jamTayang = jam;
        this.film = film;
        this.studio = studio;
    }

    public String getInfoJadwal(){
        return "Jadwal: " + jamTayang + ", Film: " + film.getJudul() + ", Studio: " + studio.getNomor();
    }
}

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
        return "Nama produk: " + namaProduk + " Harga produk: " + harga;
    }
}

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
        return super.getInfo() + " Nomor kursi: " + nomorKursi + " Jadwal: " + jadwal.getInfoJadwal();
    }
}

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

public class Promo{
    private String kodePromo;
    private double diskonPersen;

    public Promo(String kode, double diskon){
        this.kodePromo = kode;
        this.diskonPersen = diskon;
    }

    public double hitungDiskon(double total){
        return total * diskonPersen / 100;
    }
}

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
            System.out.println("Produk " + p.getNama() + " berhasil ditambahkan ke keranjang.");
        } else {
            System.out.println("Keranjang penuh. Tidak dapat menambahkan produk.");
        }
    }
    }

    public double hitungTotalHarga(){
        double total = 0;
        for (int i = 0; i < jumlahItem; i++) {
            total += keranjang[i].getHarga();
        }
        return total;
    }


public class Pembayaran{
    private Pesanan pesanan;
    private Kasir kasir;
    private Promo promo;
    private double totalBayar;

    public Pembayaran(Pesanan psn, Kasir ksr){
        this.pesanan = psn;
        this.kasir = ksr;
    }

    public void terapkanPromo(Promo prm){
        this.promo = prm;
        System.out.println("Promo diterapkan");
    }
    
    public void cetakStruk(){
        double total = pesanan.hitungTotalHarga();
        if (promo != null) {
            double diskon = promo.hitungDiskon(total);
            totalBayar = total - diskon;
            System.out.println("Total harga: " + total);
            System.out.println("Diskon: " + diskon);
            System.out.println("Total bayar: " + totalBayar);
        } else {
            totalBayar = total;
            System.out.println("Total bayar: " + totalBayar);
        }
    }
}

public class Main{

}
