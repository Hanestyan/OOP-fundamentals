public class Main { 
    public static void main(String[] args) {         
        PemesananPengiriman pesanan = new PemesananPengiriman(2.5, 15, "PKT001"); 
        
        // Layanan Reguler
        pesanan.setLayanan(new Reguler());         
        pesanan.prosesPengiriman(); 
 
        // Layanan Ekspres         
        pesanan.setLayanan(new Express());         
        pesanan.prosesPengiriman(); 
 
        // Layanan Same Day         
        pesanan.setLayanan(new SameDay());         
        pesanan.prosesPengiriman(); 
    } 
}
