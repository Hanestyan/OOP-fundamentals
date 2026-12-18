class BangunDatar {
    String nama = "Bangun Datar";

    void info() {
        System.out.println("Ini adalah " + nama);
    }
}

class Persegi extends BangunDatar {
    String nama = "Persegi";
    int sisi = 5;

    @Override
    void info() {
        System.out.println("Ini adalah " + nama + " dengan sisi " + sisi);
    }

    void hitungLuas() {
        System.out.println("Luas: " + (sisi * sisi));
    }
}

class Main {
    public static void main(String[] args) {
        BangunDatar b = new Persegi();
        b.info();
        System.out.println("Nama: " + b.nama);
    }
}