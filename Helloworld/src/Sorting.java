import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Comparator;


//class Students implements Comparable<Students>
class Students
{
    int age;
    String name;

    public Students(int age, String name)
    {
        this.age=age;
        this.name=name;
    }

    public String toString() {
        return "Student [age=" + age + ", name=" +name +"]";
    }

//	public int CompareTo(Students that)
//	{
////		return 0;
//		if(this.age >that.age)
//			return 1;
//		else
//			return -1;
//	}
}


public class Sorting {
    public static void main(String[] args){

//    	Comparator<Integer> com=new Comparator<Integer>()
//    	{
//    		public int compare(Integer i,Integer j)
//    		{
//    			if(i%10 >j%10)
//    				return 1;
//    			else
//    				return -1;
//    		}
//    	};

//    	List<Integer> nums= new ArrayList<>();
//    	nums.add(43);
//    	nums.add(31);
//    	nums.add(72);
//    	nums.add(29);

//    	Comparator<Students> com=new Comparator<Students>()
//    	{
//    		public int compare(Student i,Student j)
//    		{
//    			if(i.age >j.age)
//    				return 1;
//    			else
//    				return -1;
//    		}
//    	};

        Comparator<Students> com=(i,j) -> i.age > j.age?1:-1;

        List<Students> studs= new ArrayList<>();
        studs.add(new Students(21,"Navin"));
        studs.add(new Students(12,"John"));
        studs.add(new Students(18,"Parul"));
        studs.add(new Students(20,"Kiran"));

//    	Collections.sort(nums);
//    	System.out.println(nums);

        for(Students s:studs)
            System.out.println();

        Collections.sort(studs,com);
        for(Students s: studs)
            System.out.println(s);
    }
}






