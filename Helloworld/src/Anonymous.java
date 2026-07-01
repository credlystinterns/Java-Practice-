class A{
   public A(){
       System.out.println("Object created");
   }
    public void show(){
        System.out.println("in A show");
    }
}




public class Anonymous {
    public static void main(String[] args) {

        int marks = 99;
        marks = 99 ;

//        A obj; // reference creation
//        obj = new A();
//        // new A() is the object creation
//
          new A();  // this type of object is called anonymous object and the reference variable is not created in the stack memory . This type of object do not have a name . It has no reference
         new A().show();
//         obj.show();
    }
}
