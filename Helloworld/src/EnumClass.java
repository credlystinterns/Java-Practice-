public class EnumClass {
    public static void main(String[] args) {
        // Enum is a class but here we can not extend it or inheritance concept can not be applied here
//         Laps lap = Laps.Macbook;
//        System.out.println(lap+ ":" + lap.getPrice());

       for(Laps lap: Laps.values()){
           System.out.println(lap + ":" + lap.getPrice());
       }


        // Printing the price is tricky here as the price is private
        // The way is to use getters and setters .

    }
}

enum Laps{
    Macbook(2000) , XPS(2200) , Surface , ThinkPad(1800);
  // To store these arguments we need a constructor . and these enum constructors are always private(even if we do not write private , Java makes it private)
    // The values in brackets are passed to the enum's constructor which initializes those objects

    private  int price ;

    Laps() {   // default constructor
       price = 500;
    }
    Laps(int price) {
        this.price = price;
        System.out.println("in Laptop" + this.name()); //.name() returns the name of the enum . This works when we do not require or use parametrized constructor
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }


}
