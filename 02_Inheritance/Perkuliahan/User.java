public class User{
    private String id;
    private String phone;
    private String username;
    private String password;

    public User(){

    }
    public User(String username, String password){
        this.username = username;
        this.password = password;
    }

    public User(String id, String phone, String username, String password){
        this.id = id;
        this.phone = phone;
        this.username = username;
        this.password = password;
    }

    public boolean login(String input, String password){
        if (input.equals(this.username) && password.equals(this.password)) {
            return true;   
        }
        else if(input.equals(this.phone) && password.equals(this.password)){
            return true;
        }   
            return false;    
        }

    
}



