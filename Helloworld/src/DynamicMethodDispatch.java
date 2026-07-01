public class DynamicMethodDispatch {
    public static void main(String[] args) {
        //Q q = new Q();
//         P obj = new Q(); // We can create reference of P and object of Q i.e. Reference of the parent class and the object of the child class
//        obj.show();

        P obj = new P();
        obj.show();
        obj = new Q();
        obj.show();

        // Basically the concept is that it does not matter what is the type or reference the thing that matter is that whose object is that one?
        // Here the same method is behaving differently with different objects
        // This concept is called dynamic method dispatch - we do not know which method it will call

    }
}

class P{
     public void show(){
         System.out.println("in P show");
     }
}

class Q extends P {
    public void show(){
        System.out.println("in Q show");
    }
}
class R extends P {

}