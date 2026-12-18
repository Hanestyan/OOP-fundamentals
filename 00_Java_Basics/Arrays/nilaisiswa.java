import java.text.NumberFormat; 
 
public class nilaisiswa { 
    public static void main(String args[]) {         
        NumberFormat nf = NumberFormat.getInstance();         
        nf.setMaximumFractionDigits(2); 
        int[][] nilai = new int[4][3];         
        nilai[0][0] = 81;         
        nilai[0][1] = 90;         
        nilai[0][2] = 62;
        
        nilai[1][0] = 50;         
        nilai[1][1] = 83;          
        nilai[1][2] = 87; 
        
        nilai[2][0] = 89;
        nilai[2][1] = 55; 
        nilai[2][2] = 65;
        
        nilai[3][0] = 77;
        nilai[3][1] = 70;
        nilai[3][2] = 92; 
        
        int[] nrp = new int[4];
        nrp[0] = 1;
        nrp[1] = 2;
        nrp[2] = 3;
        nrp[3] = 4;

        System.out.println("NRP\tRata-rata");         
        for (int i = 0; i < nilai.length; i++) {              
            double total = 0; 
                        for (int j = 0; j < nilai[0].length; j++) {                  
                total += nilai[i][j]; 
            } 
            double rataRata = total / nilai[0].length;
            System.out.println(nrp[i] + "\t" + nf.format(rataRata)); 
        }       
    } 
}