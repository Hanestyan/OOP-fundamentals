public class Factorial {
   public static void main(String[] args) {
       int n = 0; 
	System.out.println("Masukkan bilangan: ");
	try {
	n = (int)System.in.read() - '0';
	} catch(Exception e) {
	System.out.println("Error: " + e.toString());
	}
       long factorial = 1;
       System.out.println("n\t n!");
       for (int i = 1; i <= n; i++) {
           factorial *= i;
	System.out.printf("%d\t %d\n", i, factorial);
	
       }
	
   }
}