public class Abstract {
    public static void main(String[] args) {
//         Car obj = new Car(); // We cannot create the object of the abstract class
//          obj.drive();
//          obj.playMusic();
         Car obj = new UpdateWagonR();
         obj.drive();
         obj.playMusic();
         obj.fly();
    }
}

abstract class Car{

    public abstract void drive();
    public abstract void fly();
    public void playMusic(){
        System.out.println("Play music");
    }
}

 abstract class WagonR extends Car{
    // We want wagonR to implement the drive method
    public void drive(){
        System.out.println("Driving...");
    }
    public void fly(){
        System.out.println("Flying...");
    }
}

class UpdateWagonR extends WagonR{  //  concrete class
       public void fly(){
           System.out.println("Flying...");
       }
}

// To have an abstract method it should be in an abstract class
