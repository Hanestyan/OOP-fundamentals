public class Pegawai{ 
 	int nip; 
 	String nama; 
 public Pegawai(int nip_pegawai){ 
 	 	this(nip_pegawai,"NoName"); 
 	} 	 
 public Pegawai(int nip_pegawai, String nama_pegawai){ 
 	 	this.nip = nip_pegawai; 
 	 	this.nama = nama_pegawai; 
 	} 	 

public static void main(String[] args){
	Pegawai emp1 = new Pegawai(1, "reza");
	Pegawai emp2 = new Pegawai(2);

System.out.println("Nama pegawai: " + emp1.nama);
System.out.println("Nip pegawai: " + emp1.nip);
System.out.println("Nama pegawai: " + emp2.nama);
System.out.println("Nip pegawai: " + emp2.nip);
}
}

