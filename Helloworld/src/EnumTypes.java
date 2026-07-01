// EnumTypesDemo.java
public class EnumTypes{

    public static void main(String[] args) {

        // 1. Simple Enum
        System.out.println("Simple Enum:");
        System.out.println(Day.MON);

        // 2. Enum with Fields & Constructor
        System.out.println("\nEnum with Fields:");
        System.out.println(Lapt.MAC.getPrice());

        // 3. Enum with Methods
        System.out.println("\nEnum with Methods:");
        OperationSimple.ADD.show();

        // 4. Constant-specific behavior
        System.out.println("\nConstant Specific Behavior:");
        System.out.println(Operation.ADD.apply(10, 5));
        System.out.println(Operation.SUB.apply(10, 5));

        // 5. Enum implementing interface
        System.out.println("\nEnum Implementing Interface:");
        Color.RED.print();

        // 6. Enum with Abstract Method
        System.out.println("\nEnum with Abstract Method:");
        System.out.println(Shape.CIRCLE.area());

        // 7. Enum Singleton
        System.out.println("\nEnum Singleton:");
        Database.INSTANCE.connect();
    }
}

/* =======================================================
   1. Simple Enum (Only Constants)
   ======================================================= */
enum Day {
    MON, TUE, WED
}

/* =======================================================
   2. Enum with Fields & Constructor
   ======================================================= */
enum Lapt {
    MAC(2000), XPS(2200), SURFACE(1500);

    private int price;

    Lapt(int price) {   // constructor
        this.price = price;
    }

    public int getPrice() {
        return price;
    }
}

/* =======================================================
   3. Enum with Methods
   ======================================================= */
enum OperationSimple {
    ADD, SUB;

    public void show() {
        System.out.println("This is an operation");
    }
}

/* =======================================================
   4. Enum with Constant-Specific Method Implementation
   ======================================================= */
enum Operation {
    ADD {
        public int apply(int a, int b) {
            return a + b;
        }
    },
    SUB {
        public int apply(int a, int b) {
            return a - b;
        }
    };

    public abstract int apply(int a, int b);
}

/* =======================================================
   5. Enum Implementing Interface
   ======================================================= */
interface Printable {
    void print();
}

enum Color implements Printable {
    RED, BLUE;

    public void print() {
        System.out.println("Color is: " + this.name());
    }
}

/* =======================================================
   6. Enum with Abstract Methods
   ======================================================= */
enum Shape {
    CIRCLE {
        double area() {
            return Math.PI * 5 * 5;
        }
    },
    SQUARE {
        double area() {
            return 4 * 4;
        }
    };

    abstract double area();
}

/* =======================================================
   7. Enum as Singleton
   ======================================================= */
enum Database {
    INSTANCE;

    public void connect() {
        System.out.println("Database connected");
    }
}
