public class Inheritance {
    public static void main(String[] args) {
        //Parent's property = child property
        // Child class accessing property of parent's class
     Calculator calculator = new Calculator();
     Calculator2 calci = new Calculator2();
     AdvancedCalculator adv =  new AdvancedCalculator();
//     int r1 = calculator.add(4,5);
//     int r2 =  calculator.sub(15,5);

        int r1 = calci.add(4,5);
        int r2 = calci.sub(15,5);
     int r3 = calci.mul(5,9);
     int r4 = adv.power(2,5);

        System.out.println(r1 + " " + r2 + " " + r3 + " " + r4);
    }
}

class Calculator{
    public int add(int n1,int n2){
        return n1 + n2 ;
    }
    public int sub(int n1,int n2){
        return n1 - n2;
    }
}
class Calculator2 extends Calculator{
    public int mul(int n1,int n2){
        return n1 * n2;
    }
    public int div(int n1,int n2){
        return n1 / n2;
    }
}
class AdvancedCalculator extends Calculator2{
    public int power(int n1,int n2){
        return  (int)Math.pow(n1,n2);
    }
}

// This is called multilevel inheritance

// Multiple Inheritance - Java does not support it
// There can not be two parent class for a single child class


