import java.lang.reflect.Array;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Hello World");

//        int num1 = 0b111;
//        System.out.println(num1);
////        int num2 = 100_000_000;
////        System.out.println(num2);
//        double num2  = 12e10;
//        System.out.println(num2);
//
//        int a = 257 ;
//        byte b = (byte)a ;
//        System.out.println(b); // b = a%256
//
//        byte c = 10;
//        byte d = 40;
//
//        int result = c*d ;
//        System.out.println(result);

        int num = 7 ;
//        System.out.println(num++);
//        System.out.println(++num);
//
//
//          int arr[] = {3,434,545,6};
//        System.out.println(Arrays.toString(arr));

//        int  nums[][] = new int[3][4] ;
//        for(int i=0;i<3;i++){
//            for (int j = 0; j < 4; j++) {
//                nums[i][j] = (int)(Math.random() * 100) ;
//            }
//        }
//
//        // Enhanced for loop
//        for(int n[]:nums){
//             for(int m:n){
//                 System.out.print(m + " ");
//             }
//            System.out.println();
//        }

       int a[][] =  new int[3][] ;// jagged array
        a[0] = new int[3];
        a[1] = new int[4];
        a[2] = new int[2];

        for(int i=0;i<3;i++){
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j]+" ");
            }

            System.out.println();
        }
    }
}