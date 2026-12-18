public class TestAbstract {
    public static void main(String args[]) {
        Weapon knife = new Knife();
        Weapon gun = new Gun(10);

        knife.attack();
        gun.info(); 
        gun.attack();
        gun.info(); 
        gun.attack();

        Knife knife2 = new Knife();
        Weapon gun2 = new Gun(10);

        knife2.attack();
        gun2.info(); 
        gun2.attack();
        gun2.info(); 
        gun2.attack();
    }
}


