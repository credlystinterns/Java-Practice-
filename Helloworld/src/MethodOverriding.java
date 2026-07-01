public class MethodOverriding {
    public static void main(String[] args) {
        D obj = new D();
        obj.show();
        obj.config();
    }
}
class C{

    public void show(){
        System.out.println("in C show");
    }
    public void config(){
        System.out.println("in C config");
    }
}

class D extends C{

     public void show(){
         System.out.println("in D show");
     }
}