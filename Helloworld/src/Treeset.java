import com.sun.source.tree.Tree;

import java.util.*;

public class Treeset {
    public static void main(String[] args) {
        // A TreeSet is a collection class that stores unique elements in a sorted order . It implements the SortedSet interface and internally uses a Red-Black tree to maintain sorting
        // Does not allow duplicates and null values . From JDK 7 onward , inserting null throws NullPointerException
        // Implements the NavigableSet interface and provides navigation methods like higher() , lower() , ceiling() and floor()
        // TreeSet is not synchronized. It must be synchronized using Collections.synchronizedSet().

        // A class must implement Comparable(or provide a Comparator) to be stored in a TreeSet
        // Built in classes like String , wrapper classses etc. already implement Comparable

        // In order to create a TreeSet , we need to create an object of the TreeSet class. The TreeSet class consists of various constructors which allow the possible creation of the TreeSet

        // TreeSet()
        // TreeSet ts = new TreeSet();
        // TreeSet(Comparator)
        // TreeSet ts = new TreeSet(Comparator comp);
        // TreeSet(SortedSet)
        // TreeSet t = new TreeSet(SortedSet s);


        // Adding Elements

        TreeSet<String> ts = new TreeSet<>();

        ts.add("Geek");
        ts.add("For");
        ts.add("Geeks");

        System.out.println(ts);

        // Accessing Elements
        String check = "Geeks";

        // check if the above string is present in the treeset or not
        System.out.println(ts.contains(check));

        System.out.println("First Value " + ts.first());

        System.out.println("Last Value " + ts.last());

        String val = "Geek" ;

        // Finding the value just greater & smaller than the above string
        System.out.println(ts.higher(val));
        System.out.println(ts.lower(val));

        // Removing the Elements

        NavigableSet<String> ns = new TreeSet<>();
        ns.add("Geek");
        ns.add("For");
        ns.add("Geeks");
        ns.add("A");
        ns.add("B");
        ns.add("Z") ;
        System.out.println("Initial TreeSet" + ns);

        // Removing a specific existing element inserted above
        ns.remove("B");

        System.out.println("After removing B" + ns);
 // Removing the first element using pollFirst() method
        ns.pollFirst();

        System.out.println("After polling first" + ns);

        ns.pollLast();

        System.out.println("After polling last" + ns);


        // Iterating through the tree set

         for(String value : ns){
             System.out.print(value + ", ");
         }
        System.out.println();

         // addAll() method

        // It is used to append all of the elements from the mentioned collection to the existing set
//
//        ns.addAll(ts);
//        System.out.println(ns);

        // ceiling() method
        // It is used to return the least element in this set greater than or equal to the given element or null if there is no such element


        String str = ns.ceiling("Codeforces");
        System.out.println(str);


        // clear() method
        // It is used to remove all the elements from a TreeSet . It does not delete the set

//        ts.clear();
//        System.out.println(ts);

         // clone() - It is used to return a shallow copy of the mentioned treeset

        TreeSet cloned_set = new TreeSet();
        cloned_set = (TreeSet)ts.clone();
        System.out.println(cloned_set);

//        Comparator cmp = ns.comparator();
//        System.out.println(cmp); // This will follow natural ordering
        // for natural ordering cmp will print null

        // .contains() is used to check if a treeset constains any particular element
        System.out.println(ns.contains("No"));

        // descendingIterator()
        // It is used to return an iterator over the elements in this set in descending order

         Iterator<String> it = ns.descendingIterator();

         while(it.hasNext()){
             System.out.println(it.next());
         }

          // descendingSet() -> returns a reversed order of set
       TreeSet<String> rev = (TreeSet)ns.descendingSet();
        System.out.println(rev);

        // first() - It returns the lowest element in the set based on its natural ordering or a custom comparator

        String firstElem = ns.first();
        System.out.println(firstElem);

        // floor -> returns the greatest element in this set less than or equal to the given element or null if there is no such element


        String floor = ns.floor("Gist");
        System.out.println(floor);

       // headSet()
        // This method will return elements of TreeSet which are less than the specified elements

        SortedSet<String> head = ts.headSet("Hello");

        Iterator iterate = head.iterator();
        while(iterate.hasNext()){
            System.out.print(iterate.next() + " ");
        }
        System.out.println();

        // higher()
        // It is used to return the least element in this set which is strictly greater than the given element
        // If no such element is there then this method returns null

        System.out.println(ns.higher("Fight"));

         // isEmpty() -> returns true if the set is empty else it returns false

        System.out.println(ns.isEmpty());


        // last() -> This method is used to return the last of the element of a TreeSet

        System.out.println(ns.last());

        // lower()
        // This method returns the greatest element in this set strictly less than the given element , or null if there is no such element

        System.out.println(ns.lower("Yellow"));

        // tailSet() -> return elements of TreeSet which are greater than or equal to the specified element
        SortedSet<String> tail = ts.tailSet("Apple");
        iterate = tail.iterator();
        while(iterate.hasNext()){
            System.out.print(iterate.next() + " ");
        }
        System.out.println();

        // subSet() -> This method will return elements ranging from Element toElement. fromElement is inclusive and toElement is exclusive

        TreeSet<String>  sub = new TreeSet<>();
        sub = (TreeSet<String>) ns.subSet("For","Geeks");

        iterate = sub.iterator();
        while(iterate.hasNext()){
            System.out.print(iterate.next() + " ");
        }
        System.out.println();

    }
}
