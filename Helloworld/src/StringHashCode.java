import java.util.Objects;

public class StringHashCode {
    public static void main(String[] args) {
          Laptop lap1 = new Laptop();
           lap1.brand = "Lenovo Yoga";
           lap1.price = 1000;

        Laptop lap2 = new Laptop();
        lap2.brand = "Lenovo Yoga";
        lap2.price = 1000;

        boolean result = (lap1 == lap2);
//        System.out.println(result); // false
        System.out.println(lap1.equals(lap2)); // false
        System.out.println(lap1.toString()); // Every time we call the obj it will call .toString() method even if we do not mention behind the scene
    // toString converts the hashcode into hexadecimal string
    }
}

class Laptop{
   String brand;
   int price;

   // creating a custom method of toString which will be called insted of the super class which gives the hexadecimal code
    public String toString(){
       // return "Hey";
        return brand + " " + price;

    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Laptop laptop = (Laptop) o;
        return price == laptop.price && Objects.equals(brand, laptop.brand);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, price);
    }

    public boolean equals(Laptop l){
        return brand.equals(l.brand) && price == l.price;
    }
}
