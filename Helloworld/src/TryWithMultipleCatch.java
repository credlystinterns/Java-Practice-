import java.lang.Exception;

public class TryWithMultipleCatch {
    public static void main(String[] args) {
         int i = 0;
         int j = 0 ;
//         int nums[] = new int[5];
//         String str = null ;
         try{
             j = 18/i;
             if(j==0){
                 throw new ArithmeticException(); // Since we are throwing compiler will catch it

             }
//             System.out.println(str.length());
//             System.out.println(nums[1]);
//             System.out.println(nums[5]);
         }catch(ArithmeticException e){
//                 System.out.println("Cannot divide by zero");
             // let handle the error
              j = 18/1 ; // I do not want to print the error
             System.out.println("That's the default output");
         }
//         catch(ArrayIndexOutOfBoundsException e){
//             System.out.println("Stay in your limit");
//         }
         catch(Exception e){
             // Exception is a parent class it can handle all the exceptions
             System.out.println("Exception" + e);
         }
        System.out.println(j);
        System.out.println("Bye");
    }
}
