import java.util.HashMap;
import java.util.Map;

public class Hashmap {
    public static void main(String[] args) {
        Map<String,Integer> mp = new HashMap<>();
        // Map itself is an interface
        mp.put("Navin",56);
        mp.put("Harrison",60);
        mp.put("Raja",50);
        mp.put("Karl",92);
        mp.put("Karl",90);
        System.out.println(mp);
        // keys are unique

        for(Map.Entry<String,Integer> entry:mp.entrySet()){
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
// HashTable works similar to map but it supports synchronization which is useful for the multithreading .
    }
}
