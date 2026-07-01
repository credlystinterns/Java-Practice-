public class Exception {

    public static void main(String[] args) {
        // compile time
        // Run time
        // Logical

//         int i = 0;
//         int j = 18 / i ;
//        System.out.println(j);

        int i =  0 ;
        int j = 0 ;
        try{
            j = 18 /  i ;
        }catch(ArithmeticException e){  // we have to catch the error object
            System.out.println("Something went wrong");
        }
        System.out.println(j);
        System.out.println("Bye");
    }
}
