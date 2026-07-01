public class LambdaEx {
    public static void main(String[] args) {
         // We just simplify our anonymous class using lambda ex.
//        Interface3 obj = () ->
//        {
//            System.out.println("in Interface3 show");
//
//        };
//        obj.show();
        Interface3 obj = (int i) ->

            System.out.println("in Interface3 show" + i);
             obj.show(5);

             // Lambda Ex. with return statement
             Interface4 obj1 = (i,j) -> i + j;

             int res = obj1.add(6,8);
        System.out.println("res = " + res);
    }
}
  interface Interface3{
     void show(int i);

  }

  interface Interface4{
     int add(int a,int b);
  }
