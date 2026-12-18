public class Siswa {     
public int nrp; 
 
    public Siswa(int i) { 
 	nrp=i; 
    }  
    public void setNrp(int i) {         
	nrp=i;     } 
    public int getNrp() {         
	return nrp; } 
} 

public class TestV3 { 
    public static void main(String args[]) {         
	Siswa anak=new Siswa(0);         
	anak.setNrp(5);
	anak.getNrp(); 
        System.out.println(anak.nrp);
	System.out.println(anak.getNrp()); 
    } 
}
 
