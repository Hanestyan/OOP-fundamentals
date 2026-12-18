public class Gun extends Weapon{
    public int bullets;

    public Gun(int bullets){
        this.bullets = bullets;
    }
    @Override
    public void attack(){
        System.out.println("Menembakkan peluru");
        this.bullets--;
        System.out.println("Sisa peluru: " + this.bullets);        
    }

}