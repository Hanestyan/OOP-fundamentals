public class Ballpoint implements Drawable, LaserPointer, StorageMedia {
    @Override
    public void draw() {
        System.out.println("Ballpoint: Menulis dan menggambar di atas kertas.");
    }

    @Override
    public void laserPointer() {
        System.out.println("Ballpoint: Menyorotkan laser pointer untuk presentasi.");
    }

    @Override
    public void storageMedia() {
        System.out.println("Ballpoint: Menyimpan file melalui memori USB bawaan.");
    }
}