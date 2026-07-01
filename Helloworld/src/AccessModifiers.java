public class AccessModifiers {
    public static void main(String[] args) {
        D1 d1 = new D1();
//        System.out.println(d1.marks); // It will throw error as marks is private in d1

    }
}

class D1 {
 // For different packages we have to mention all the variables as public to access them outside the package
    // With in the package not necessary

    // public can be accessed from anywhere
    private int marks = 75;

}


//default / private protected can be accessed with in same packages
// protected can not be used in the other packages
// private can be used with in the same class irrespective of the packages