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