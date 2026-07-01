public class Static {
    public static void main(String[] args) throws ClassNotFoundException {
        Class.forName("Mobile");
       Mobile obj1 = new Mobile();
        obj1.brand = "Apple";
        obj1.price = 1500 ;
//        obj1.name = "SmartPhone";
         Mobile.name = "SmartPhone";
        Mobile obj2 = new Mobile();
        obj2.brand = "Samsung";
        obj2.price = 1700 ;
//        obj2.name = "SmartPhone";
          Mobile.name = "SmartPhone";
        obj1.name = "Phone"; // static variable is shared by all the objects
        obj1.show();
        obj2.show();

        Mobile.show1();
    }
}

// A static variable can be called or used with the help of class name
// In non-static methods we can use static variables
class Mobile{
//    Instance Variable
    String brand;
    int price ;
   static String name;   // making the variable static makes the variable common to all the object
// static means we are making something which is a class member and not object member

// static block would be created only once irrespective of howmany objects you create
    static {
        name = "Phone";
    System.out.println("in static block");
    }
    public Mobile(){  // Every time we create object it will call constructor
        brand = "";
        price = 200;
        System.out.println("in constructor");
    }
    public void show(){
        System.out.println(brand+" : "+ price + " : " + name);
    }
    public static void show1(){
        System.out.println("It is a static method");
    }
}

// For non-static method we have to create object to access it
// we can not use non-static variable inside a static method it will throw an error
// make main static so that to call main we do not need object
// static block is always first called


// Camel casing
// class & interface - Calc , Runable
// variable and method - marks, show()
// constants - PIE , BRAND

// obj in the stack memory is the reference variable and it calls the object which is in heap memory
