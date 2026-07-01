public class AnonymousInnerClass {
// Anonymous means something which does not have a name

    public static void main(String[] args) {

       // X obj = new Y() ; // We are overriding the method of X by Y.
         X obj = new X()
        {

            // It will be used to call the new implementation
            public void show () {
            System.out.println("in new show");
        }
        };

        obj.show();
    }

}

class X{
    public void show(){
        System.out.println("in X show");
    }

}

class Y extends X{
    public void show(){
        System.out.println("in Y show");
    }
}
