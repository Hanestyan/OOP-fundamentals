public class Mahasiswa extends User{
    private Dosen dosenwali;
    private String kelas;

    public Mahasiswa(){
        super();
    }
    //overloading 1
    public Mahasiswa(String username, String password){
        super(username, password);
    }
    //overloading 2
    public Mahasiswa(String id, String phone, String username, String password, String kelas){
        super(id, phone, username, password);
        this.dosenwali = null;
        this.kelas = kelas;
    }
}