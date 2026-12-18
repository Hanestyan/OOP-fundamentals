import java.util.Scanner;

public class eca {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("String masukan : ");
        String kalimat = input.nextLine();
        
            if (kalimat.length() > 0) {
            char hurufPertama = kalimat.charAt(0);
            char hurufTerakhir = kalimat.charAt(kalimat.length() - 1);

            char pertamaKecil = Character.toLowerCase(hurufPertama);
            char pertamaBesar = Character.toUpperCase(hurufPertama);
            
            char terakhirKecil = Character.toLowerCase(hurufTerakhir);
            char terakhirBesar = Character.toUpperCase(hurufTerakhir);
         
            String hasil = "";
   
            for (int i = 0; i < kalimat.length(); i++) {
                char karakterSaatIni = kalimat.charAt(i);
                
                if (karakterSaatIni == pertamaKecil) {
                    hasil += terakhirKecil;
                    
                } else if (karakterSaatIni == pertamaBesar) {
                    hasil += terakhirBesar;
                    
                } else if (karakterSaatIni == terakhirKecil) {
                    hasil += pertamaKecil;
                    
                } else if (karakterSaatIni == terakhirBesar) {
                    hasil += pertamaBesar;
                    
                } else {
                    hasil += karakterSaatIni; 
                }
            }
            
            System.out.println("String hasil : " + hasil);
            
        } else {
            System.out.println("String tidak boleh kosong!");
        }
        
        input.close();
    }
}