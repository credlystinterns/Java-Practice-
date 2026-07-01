public class FunctionalInterface {
    public static void main(String[] args) {
       // Interface1 obj = new Interface1() ;
        // As Interface is abstract and can not be instantiated we have to implement it through class and provide the object of class
//         Interface1 obj = new Interface2();
//         obj.show();

        // The other way to do this by using anonymous class

        Interface1 obj = new Interface1() {

            public void show() {
                System.out.println("in Interface1 show");
            }
        };
        obj.show();
    }
}

@java.lang.FunctionalInterface
interface Interface1 {
    void show();
}

// we can access the show() by implementing the interface by a class and creating the object for that class

class Interface2 implements Interface1 {

    public void show() {
        System.out.println("in Interface2");
    }
}


// Lambda Expression can be used only with functional interface
