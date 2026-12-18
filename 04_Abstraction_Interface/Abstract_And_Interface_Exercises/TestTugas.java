public class TestTugas {
    public static void main(String[] args) {
        UsbFlash flashdisk = new UsbFlash();
        Gun2 pistol = new Gun2();
        Ballpoint pulpenPintar = new Ballpoint();

        System.out.println("Uji UsbFlash");
        flashdisk.storageMedia();

        System.out.println("Uji Gun");
        pistol.laserPointer();

        System.out.println("Uji Ballpoint Multifungsi");
        pulpenPintar.draw();
        pulpenPintar.laserPointer();
        pulpenPintar.storageMedia();
    }
}