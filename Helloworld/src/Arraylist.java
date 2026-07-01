import java.util.ArrayList;
import java.util.Collection;
import java.util.*;

public class Arraylist {
    // Collection belongs to util package
    public static void main(String[] args) {
       List <Integer> nums = new ArrayList<Integer>();
       // values which are added are of object type
        nums.add(6);
        nums.add(5);
        nums.add(8);
        nums.add(2);

        // We can directly print collection
//        System.out.println(nums);
        System.out.println(nums.get(2));
        System.out.println(nums.indexOf(5));
//        for(Object n : nums){
//             int num = (Integer)n;
//            System.out.println(num);
//        }
    }
}
