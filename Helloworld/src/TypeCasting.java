public class TypeCasting {
    public static void main(String[] args) {
//         double d = 4.5;
//         int i = (int) d ; // Type casting
//        System.out.println(i);
//          One obj = new One(); // type is One and object is one as well
//          obj.show1();
          // we can not call show2 because we do not have show2 inside One
             One obj = (One) new Two(); // This is called upcasting - we are going up i.e. upto parent . This is not compulsory and implicitly happen behind the scene

             obj.show1();
             // Here is One is super class and B is subclass

//             obj.show2() ;  It will throw error because obj is having reference of One but it is an Object of Two so it can not access the method of Two
        // There fore two handle this problem we will use downcasting

        Two obj1 = (Two)obj ; // We are downcasting obj to obj1 i.e. from parent to child reference



    }

}

class One{
    public void show1(){
        System.out.println("show1");
    }
}
class Two extends One{
    public void show2(){
        System.out.println("show2");
    }
}
