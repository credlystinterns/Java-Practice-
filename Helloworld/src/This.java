public class This {
    public static void main(String[] args) {
      Bx obj = new Bx();

    }
}

class Ax{
      public Ax(){
          super();
          System.out.println("in A");
      }
      public Ax(int n){
          super();
          System.out.println("in A int");
      }
}
class Bx extends Ax{

   public Bx(){

  super();
       System.out.println("in B");
   }
   public Bx(int n){
       this(); // it will execute the constructor of the same class i.e. default constructor
       System.out.println("in B int");
   }
}

// When an object is created it will call the subclass and superclass of both
// Every method in java has a method called super() is there by default therefore the parent's method get's printed first before child
// super() - means call the constructor of the super class
// For parametrized constructor explicitly you have to mention super().
// super() for the parent class is the object class as every class in java extends object class
//  for parent class we will call the constructor of the object class when we call super in the parent class
