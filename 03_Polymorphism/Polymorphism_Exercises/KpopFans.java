public class KpopFans extends Fans{
    public KpopFans(){
        super();
    }
    
    public KpopFans(String name){
        super(name);

    }

    public void watchingPerformance(Musician musician, String expression){
        showName();
        System.out.println(expression + " melihat idolanya");
        musician.perform();
    }

}