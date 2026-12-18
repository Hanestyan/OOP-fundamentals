class ForDemo {   	
public static void main(String[] args){   	 	
int x [] = {1,2,3,4,5,6,7,8,9,10};
//akses nama variabel dan panjangnya  	 	
for(int i=0; i<x.length; i++){  
	System.out.println("Count is: " + x[i]);  
 	 	} 
//akses dengan memnggunakan for each 
for(int n : x){
	System.out.println("Count is: " + n); }
 	}  
} 
