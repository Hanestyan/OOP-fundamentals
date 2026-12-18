public class UnitKendaraan{
    private String kodeUnit;
    private double tarifPerjam;

    public UnitKendaraan(String kode, double tarif){
        this.kodeUnit = kode;
        this.tarifPerjam = tarif;
    }
    public double hitungBiaya(int durasi){
        this.durasi = 2;
        return tarifPerjam * this.durasi;
    }
}
