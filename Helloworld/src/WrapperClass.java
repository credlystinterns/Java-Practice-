public class WrapperClass {
     // Collections have object types & not primitive types
    // Wrapper class - For every primitive type we will have a class for it
    // int - Integer , char - Character , double - Double

    public static void main(String[] args) {
         int num =  7 ; // primitive variable
     //    Integer num1 = 8;          // Reference Variable
     //   System.out.println(num1);

        Integer num2 = num ; // boxing - The conversion will be automatic therefore it is termed as auto-boxing

        int num3 = num2.intValue(); // To convert the non-primitive value to primitive value in integer we will use the method intValue()
        // This is called as unboxing
        int num4 = num2 ; // Unboxing occurs automatically . So, This is termed as auto-unboxing

        System.out.println(num2);
        System.out.println(num3);
        System.out.println(num4);

     String str = "12" ;
        System.out.println(Integer.parseInt(str));


    }

}
