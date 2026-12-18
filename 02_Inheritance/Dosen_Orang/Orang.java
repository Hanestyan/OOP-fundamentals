public class Orang {
    protected String nama;
    protected int umur;

    //overloading 1
    public Orang(String nama) {
        this.nama = nama;
    }

    //overloading 2
    public Orang(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }
}