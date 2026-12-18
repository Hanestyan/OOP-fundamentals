public class Truk{
private double muatan;
private double muatanmaks;

  public Truk(double beratmaks){
  this.muatanmaks = beratmaks;
  this.muatan = 0.0;
  }

  public double getMuatan(){
  return this.newtsToKilo(this.muatan);
  }

  public double getMuatanMaks(){
  return this.muatanmaks;
  }
  
  public boolean tambahMuatan(double berat){
  double tambahanNewtons = kiloToNewts(berat);
  
  if((this.muatan + tambahanNewtons) <= kiloToNewts(this.muatanmaks)){
   this.muatan += tambahanNewtons;
   return true;
  } else{
   return false;
  } 
  }

  public double newtsToKilo(double berat){
  return berat / 9.8;
  }

  public double kiloToNewts(double berat){
  return berat * 9.8;
  }
}
public class TesTugas2{
public static void main(String args[]){
  boolean status;
  Truk truk = new Truk(900);

System.out.println("Muatan maksimal = "+truk.getMuatanMaks());
status = truk.tambahMuatan(500.0);
System.out.println("Tambah muatan : 500");

if (status)
  System.out.println("Ok");
else
  System.out.println("Gagal");

status = truk.tambahMuatan(300.0);
System.out.println("Tambah muatan : 300");

if (status)
  System.out.println("Ok");
else
  System.out.println("Gagal");

status = truk.tambahMuatan(150.0);
System.out.println("Tambah muatan : 150");

if (status)
  System.out.println("Ok");
else
  System.out.println("Gagal");

status = truk.tambahMuatan(50.0);
System.out.println("Tambah muatan : 50");

if (status)
  System.out.println("Ok");
else
  System.out.println("Gagal");
  System.out.println("Muatan sekarang = " + truk.getMuatan());
}
}
