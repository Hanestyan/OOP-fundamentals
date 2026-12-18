public class MultiTabungan {
    private int saldo; 
    public MultiTabungan(int initsaldo) {
        this.saldo = initsaldo;
    }
    public int getSaldo() {
        return this.saldo;
    }
    private int konversiKeIDR(int jumlah, String mataUang) {
        if (mataUang.equalsIgnoreCase("AUD")) {
            return jumlah * 10000;
        } else if (mataUang.equalsIgnoreCase("USD")) {
            return jumlah * 9000;
        } else {
            return jumlah;         
	}
    }

    public void simpanUang(int jumlah, String mataUang) {
        int jumlahIDR = konversiKeIDR(jumlah, mataUang);
        this.saldo += jumlahIDR;
    }

    public boolean ambilUang(int jumlah, String mataUang) {
        int jumlahIDR = konversiKeIDR(jumlah, mataUang);
        if (this.saldo >= jumlahIDR) {
            this.saldo -= jumlahIDR;
            return true;
        } else {
            return false;
        }
    }
}


public class TesMultiTabungan {
    public static void main(String[] args) {
        MultiTabungan tabungan = new MultiTabungan(100000);         
        System.out.println("Saldo Awal: Rp " + tabungan.getSaldo());
        
        tabungan.simpanUang(10, "AUD");
        System.out.println("Setelah simpan 10 AUD, Saldo: Rp " + tabungan.getSaldo());

        boolean statusAmbil = tabungan.ambilUang(5, "USD");
        if (statusAmbil) {
            System.out.println("Berhasil ambil 5 USD. Saldo sekarang: Rp " + tabungan.getSaldo());
        } else {
            System.out.println("Gagal ambil 5 USD. Saldo tidak cukup.");
        }
    }
}