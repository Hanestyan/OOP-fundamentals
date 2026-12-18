import java.io.BufferedReader;
import java.io.InputStreamReader;

public class cekkabisat {

public static void main(String[] args){
BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
int tahun = 0;

while(true){
System.out.print("Masukkan tahun (1900-2005) : ");
try {
    String input = reader.readLine(); 
    tahun = Integer.parseInt(input); 
} catch (Exception e) {
    System.out.println("Error input: " + e.getMessage());
}

if (tahun < 1900){
	System.out.println("Maaf, tahun input dibawah 1900"); }
else if (tahun > 2005){
	System.out.println("Maaf, tahun input diatas 2005"); }
else {
	if ((tahun % 400 == 0) || (tahun % 4 == 0 && tahun % 100 != 0)) {
		System.out.println(tahun + " adalah tahun kabisat"); }
	else {
		System.out.println(tahun + " bukan tahun kabisat"); 
}
}
}
}
} 

