import java.util.Scanner;

public class chgwords{
public static void main(String[] args){
	Scanner input = new Scanner(System.in);

	System.out.println("Kata Utama: ");
	String kataUtama = input.nextLine();
	System.out.println("Kata yang diganti: ");
	String kataLama = input.nextLine();
	System.out.println("Kata pengganti: ");
	String kataBaru = input.nextLine();
	
	String hasil = kataUtama.replace(kataLama, kataBaru);
	System.out.println("Kalimat Utama menjadi: " + hasil);
}}
	



