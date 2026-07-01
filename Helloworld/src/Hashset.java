import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class Hashset {
    public static void main(String[] args) {
//        Set<Integer> nums = new HashSet<Integer>();
        Set<Integer> nums = new TreeSet<Integer>();
        nums.add(6);
        nums.add(5);
        nums.add(8);
        nums.add(2);
        nums.add(6);
        nums.add(5);

        for(int n :nums){
            System.out.println(n); // It will not follow the sequence
        }
        // set basically is the collection of unique values and it does not support index value
       // Treeset is used for storing the values in sorted order

        //
        Iterator<Integer> it = nums.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}
