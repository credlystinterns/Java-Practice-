public class AbstractAnonymous {
    public static void main(String[] args) {
//         AA obj = new BB();

//         obj.show();

        AA obj = new AA(){
            public void show () {
                System.out.println("in new show");
            }
            public void config(){
                System.out.println("in new config");
            }
        };
         obj.show();
         obj.config(); // To call the method here we have to first declare the method in the abstract class

    }
}

abstract class AA{
    public abstract void show();
   public abstract void config();
}

//// solution of not instantatiation of the object of the abstract class is to inherit a child class and override the method in it
//
//class BB extends AA{
//    @Override
//        public void  show () {
//        System.out.println("in new show");
//        }
//}

// As we are using the method only once why to create such an additional class then?
// there fore , we will create anonymous class and that will work also

