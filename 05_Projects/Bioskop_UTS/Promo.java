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