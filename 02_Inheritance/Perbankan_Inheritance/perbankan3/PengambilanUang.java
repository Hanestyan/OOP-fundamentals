package perbankan3;

public class PengambilanUang extends Tabungan{
private int proteksi;

public PengambilanUang(int saldo){
super(saldo);
this.proteksi = 0;
}

public PengambilanUang(int saldo, int tingkatBunga){
super(saldo);
this.proteksi = tingkatBunga;
}

// Overriding: Menimpa aturan ambilUang dari class bapaknya
@Override
public boolean ambilUang(int jumlah) {
        // Cek apakah sisa saldo setelah penarikan masih aman dari batas proteksi
        if ((saldo - jumlah) >= proteksi) {
            saldo -= jumlah; // Langsung potong saldo karena atributnya protected
            return true;
        } else {
            return false; // Tolak penarikan jika melanggar batas proteksi
        }
    }
}

