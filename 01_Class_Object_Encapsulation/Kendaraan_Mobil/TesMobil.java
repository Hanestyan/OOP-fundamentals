public class Mobil {
    private String merk;
    private String warna;
    private String jenis;
    private int kapasitasMesin;
    private int kapasitasPenumpang;

    public Mobil(String merk, String warna, String jenis, int kapasitasMesin, int kapasitasPenumpang) {
        this.merk = merk;
        this.warna = warna;
        this.jenis = jenis;
        this.kapasitasMesin = kapasitasMesin;
        this.kapasitasPenumpang = kapasitasPenumpang;
    }

    public void infoMobil() {
        System.out.println("Merk                : " + merk);
        System.out.println("Warna               : " + warna);
        System.out.println("Jenis               : " + jenis);
        System.out.println("Kapasitas Mesin     : " + kapasitasMesin + " cc");
        System.out.println("Kapasitas Penumpang : " + kapasitasPenumpang + " orang");
        System.out.println("----------------------------------------");
    }
}


public class TesMobil {
    public static void main(String[] args) {
        Mobil mobil1 = new Mobil("Toyota", "Biru", "minibus", 2000, 7);
        Mobil mobil2 = new Mobil("Daihatsu", "Hitam", "pick up", 1500, 2);
        Mobil mobil3 = new Mobil("Suzuki", "Silver", "suv", 1800, 5);
        Mobil mobil4 = new Mobil("Honda", "Merah", "sedan", 1300, 5);
        System.out.println("=== INFO MOBIL 1 ===");
        mobil1.infoMobil();
        System.out.println("=== INFO MOBIL 2 ===");
        mobil2.infoMobil();
        System.out.println("=== INFO MOBIL 3 ===");
        mobil3.infoMobil();
        System.out.println("=== INFO MOBIL 4 ===");
        mobil4.infoMobil();
    }
}