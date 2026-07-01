class Calc
{ // class is the designer
    public int sum(int a,int b)
    {
        return a+b;
    }
    public double sum(double a,double b){
         return  a + b ;
    }
}


public class Demo {

    public static void main(String[] args) {
//        Calc c = new Calc();
//        System.out.println(  c.sum(5.5,6.9));

        Student s1 = new Student();
        s1.rollno = 25;
        s1.name = "Arav";
        s1.marks = 95;

        Student s2 = new Student();
        s2.rollno = 35;
        s2.name = "Harsh";
        s2.marks = 98;

        Student s3 = new Student();
        s3.rollno = 40;
        s3.name = "Kiran";
        s3.marks = 90;
  // manually creating the objects & assigning it to the array
        Student students[] = new Student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        for(int i = 0 ; i<students.length; i++){
            System.out.println(students[i].name +":"+students[i].marks);
        }

//         for each loop is enhanced for loop

        for(Student stud:students){
            System.out.println(stud.name + ":"+stud.rollno);
        }

    }


}

class Student{
    int rollno;
    String name;
    int marks;
}


