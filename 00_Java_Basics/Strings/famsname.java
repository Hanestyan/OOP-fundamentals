import java.util.Scanner;

public class famsname{
	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
        System.out.println("Input nama pertama : ");
        String nama1 = input.nextLine();
	System.out.println("Input nama kedua: ");
	String nama2 = input.nextLine();
	
	int spasi1 = nama1.lastIndexOf(" ");
        int spasi2 = nama2.lastIndexOf(" ");
        
        if (spasi1 != -1 && spasi2 != -1) {
        
            String depan1 = nama1.substring(0, spasi1); 
            String keluarga1 = nama1.substring(spasi1 + 1); 
            
            String depan2 = nama2.substring(0, spasi2);
            String keluarga2 = nama2.substring(spasi2 + 1);
            
            System.out.println("\nOutput : String nama pertama : " + depan1 + " " + keluarga2);
            System.out.println("String nama kedua : " + depan2 + " " + keluarga1);
            
        } else {
            System.out.println("\nError");
        }
        
        input.close();
    }
}




	




	