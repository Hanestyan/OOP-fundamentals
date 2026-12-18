public class Dosen extends User{
    private String pangkat;
    private String golongan;
    private String key;

    public Dosen(){
        super();
    }

     //overloading 1
    public Dosen(String username, String password){
        super(username, password);
    }
    //overloading 2
    public Dosen(String username, String password, String key){       
        super(username, password);
        this.key = key;
    }

    @Override 
    public boolean login(String input, String password){
        return super.login(input, password);
    }

    //overloading
    public boolean login(String input, String password, String key){
        boolean cekvalid = super.login(input, password);
        if (cekvalid && key.equals(this.key)) {
            return true;
        }
        else{
            return false;
        }
    }
}
