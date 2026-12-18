//atribut
public class Buku {
    public String judul;
    public int halaman;

//method
    public void bacaBuku() {
        System.out.println("Membaca buku berjudul: " + judul);
        System.out.println("Total halaman: " + halaman);
    }
}

public class TesBuku {
    public static void main(String[] args) {
        Buku novel = new Buku();
        novel.judul = "kisah kasih di sekolah";
        novel.halaman = 67;
        System.out.println("Judul Buku   : " + novel.judul);
        System.out.println("Jumlah Hal   : " + novel.halaman);
        novel.bacaBuku();
    }
}