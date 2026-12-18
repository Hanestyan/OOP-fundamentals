import java.util.Scanner;

public class searchindex {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input Kalimat : ");
        String kalimat = input.nextLine();
        
        System.out.print("Karakter yang dicari: ");
        char target = input.next().charAt(0); 
        
        System.out.print("Output: Karakter '" + target + "' terdapat pada indek ");
        
        boolean isPertama = true;
        
            for (int i = 0; i < kalimat.length(); i++) {
            if (kalimat.charAt(i) == target) {
                if (!isPertama) {
                    System.out.print(", ");
                }
                System.out.print(i); 
                isPertama = false;   
            }
        }
        System.out.println(); 
        input.close();
    }
}