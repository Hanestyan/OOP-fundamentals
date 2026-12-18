public class searcharray{
	public static void main(String[] args){
	int[][] arrayOfInts = { { 32, 87, 3, 589 }, { 12, 1076, 2000, 8 },                                
 	 	 	       { 622, 127, 77, 955 }};         
	int target = 12;
	boolean found = false;
	
	cari:
	for(int i=0; i<arrayOfInts.length; i++){
	for(int j=0; j<arrayOfInts[i].length; j++){
	
	if(arrayOfInts[i][j] == target){
	System.out.println("found "+ target + " at " + i + "," + j);
	found = true;
	break cari; }
	
	} } } } 

	