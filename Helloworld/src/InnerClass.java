public class InnerClass {

    // class inside another class
    public static void main(String[] args) {
        Exterior ext =  new Exterior();
        ext.show();
         Exterior.Inner obj1 = ext.new Inner();

    }
}


 class Exterior{
    int age;

    public void show(){
        System.out.println("in show");
    }
    class Inner{
        public void config(){
            System.out.println("in config");
        }
    }
}
