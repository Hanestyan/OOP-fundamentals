class Buku {
    private String judul;
    private String penulis;
    private double harga;

    public Buku(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
        this.harga = 0.0;
    }

    public void setHarga(double hargaBaru) {
        this.harga = hargaBaru;
    }

    public String getDetail() {
        return judul + " oleh " + penulis;
    }

    public void cetakInfo() {
        System.out.println("Buku: " + getDetail() + " | Harga: Rp" + harga);
    }
}

class Kalkulator {
    private double hasilTerakhir;

    public Kalkulator() {
        this.hasilTerakhir = 0;
    }

    public double tambah(double a, double b) {
        this.hasilTerakhir = a + b;
        return this.hasilTerakhir;
    }

    public double getHasilTerakhir() {
        return this.hasilTerakhir;
    }

    public void reset() {
        this.hasilTerakhir = 0;
        System.out.println("Kalkulator di-reset ke 0.");
    }
}

class Mahasiswa {
    private String nama;
    private String nrp;
    private double ipk;

    public Mahasiswa(String nama, String nrp) {
        this.nama = nama;
        this.nrp = nrp;
        this.ipk = 0.0;
    }

    public void updateIpk(double ipkBaru) {
        this.ipk = ipkBaru;
    }

    public boolean cekStatusLulus() {
        return this.ipk >= 2.0; 
    }

    public String sapa(String namaDosen) {
        return "Halo Pak/Bu " + namaDosen + ", saya " + this.nama + " siap belajar";
    }
}

public class TugasF {
    public static void main(String[] args) {
        Buku buku1 = new Buku("Pemrograman Java", "Rengga Asmara");
        buku1.setHarga(120000);
        buku1.cetakInfo();

        Kalkulator kal = new Kalkulator();
        System.out.println("Hasil 10 + 15 = " + kal.tambah(10, 15));
        kal.reset();

        Mahasiswa mhs1 = new Mahasiswa("Lugas", "312350001");
        mhs1.updateIpk(3.8);
        System.out.println(mhs1.sapa("Budi"));
        System.out.println("Status Lulus? " + mhs1.cekStatusLulus());
    }
}