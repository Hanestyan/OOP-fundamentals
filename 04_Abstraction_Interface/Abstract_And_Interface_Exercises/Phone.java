public class Phone{
    public String phoneNumber;
    public void call(){

    } 
    public void receiveCall(){

    }
}

public interface Camera{

    public void captureImage();
}

public interface CardReader{

    public void readCard();
}

public class Lens {
   System.out.println("Lensa leica");
}

public class SmartPhone extends Phone implements Camera, CardReader{
    public Lens lens;

    @Override
    public void call(){

    }
    @Override
    public void receiveCall(){

    }
    @Override
    public void captureImage(){

    }
    @Override
    public void readCard(){
        
    }
}
