public class Siswa {     
	int nrp; 
    	String nama; 
    public void setNrp(int i) {         
	nrp=i; 
    }  
    public void setNama(String i) {         
	nama=i; 
    } 
} 

public class TestV2 { 
    public static void main(String args[]) {         
	Siswa anak=new Siswa();         
	anak.setNrp(5);
	anak.setNama("lugas"); 
        System.out.println(anak.nrp);
	System.out.println(anak.nama); 
    } 
} 
