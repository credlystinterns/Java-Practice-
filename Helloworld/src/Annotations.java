public class Annotations {
// Annotations means a suplement to the compiler or runtime or also it is called as metadata
public static void main(String[] args) {
    H obj = new H();
    obj.showTheDataWhichBelongsToThisClass();
}

}

class G{
    public void showTheDataWhichBelongsToThisClass(){
        System.out.println("in G show");
    }
}
class H extends G{
       @Override
       public void showTheDataWhichBelongsToThisClass(){
        System.out.println("in H show");
       }
}
// @ Deprecated - Removed from the java language

