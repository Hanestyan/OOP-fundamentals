public class deretfibo{
  public static void main(String[] args) {
	int a = 0;
	int b = 1;
	int n = 0;
  System.out.println("Masukkan berapa deret Fibonacci: ");	
	try {
	n = (int)System.in.read() - '0';
	} catch(Exception e) {
	System.out.println("Error: " + e.toString());
	}
	
	for (int i=1; i<=n; i++){
	System.out.print(b + " ");
	int next = a + b;
	a = b;
	b = next; }
	
  System.out.println();
} 
}
