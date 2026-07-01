public class FinalKeyword {
    public static void main(String[] args) {
         // final keyword - can be used with variable , method , class
//         int num = 8 ;
//         num = 9 ;
//         // we can make the value of the variable constant using final keyword
//        System.out.println(num);

//          Cal obj = new Cal();
//          obj.show();
//          obj.add(4,5);

        AdvCal obj = new AdvCal();
        obj.show();
        obj.add(43,5);
    }
}

class Cal{  // final class means it can not have sub-class . We will be stopping the inheritance
    public final void show(){
        System.out.println("in Calc Show");
    }
    public void add(int a , int b){
        System.out.println(a+b);
    }
}
class AdvCal extends Cal{
//   public void show(){
//       System.out.println("By John");
//   }
    // Making the parent method final prevents it form being overriden by the child method
}

