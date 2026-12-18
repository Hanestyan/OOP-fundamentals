import java.util.Scanner;
   
class cekprima {
  public static void main(String args[]){
    Scanner input = new Scanner(System.in);
    int n,i;
    boolean prima = true;
    System.out.print("Masukkan bilangan: ");
    n = input.nextInt();
    if (n == 0 || n == 1) {
      prima = false;
    }
    else {
      for (i = 2; i <= n / 2; i++) {
        if (n % i == 0) {
          prima = false;
          break;
        }
      }
    } 
    if (prima)
      System.out.println( n + " adalah bilangan prima");
    else
      System.out.println( n + " bukan termasuk bilangan prima");
  }
}