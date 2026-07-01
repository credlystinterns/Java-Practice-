public class Interface {
    public static void main(String[] args) {

        zz obj;
        obj = new abc();

        obj.show();
        obj.config();

        // zz.area = "Delhi";  // ❌ not allowed (final)

        System.out.println(zz.area);

        Computer lap = new Laptops();
        Computer desk = new Desktop();

        Developer Nirmalya = new Developer();
        Nirmalya.devApp(lap);
    }
}

//abstract class zz{
//    public abstract void show();
//    public abstract void config();
//}

// when we have only abstract methods in the abstract classes there is another way of doing it that is to create interface
interface zz{
    // Interface are by default public abstract
    // Interface is just like a class but all the methods are by default public abstract
    //  We can not instantiate in interface also
    // Interface is the design
    // we will create object of the class and interface will only show us the design

    int age = 44;              // public static final
    String area = "Mumbai";    // public static final

    void show();
    void config();
}

class abc implements zz{

    public void show(){
        System.out.println("in show");
    }

    public void config(){
        System.out.println("in config");
    }
}


// There should not be any mismatch in the reference while working with classes and objects
// Need of interface
//class Computer{ // This one can be replaced by the interface
//     public void code(){
//
//     }
//}

interface Computer{
     public abstract void code();
}

class Laptops implements  Computer{
     public void code(){
         System.out.println("code,compile,run");
     }
}

class Desktop implements Computer{
    public void code(){
        System.out.println("code,compile,run - faster");
    }
}

class Developer{
     public void devApp(Computer lap){
          lap.code();
     }
}

