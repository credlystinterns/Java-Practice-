public class Encapsulation {
    public static void main(String[] args) {
          Human obj =  new Human();
//          obj.age = 11; // if we make it private we can not access  it outside class
//          obj.name = "Navin";
           obj.setName("Nirmalya");
           obj.setAge(22);
        System.out.println(obj.getName()+" "+obj.getAge());

    }
}

class Human{
    private String name;
    private int age;

    public int getAge() {
        return age;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
     public void setAge(int age) {
        this.age = age ;
     }


}
