public class Enum {
    public static void main(String[] args) {
        // Enums are named constants we create
        // while we multiple constants instead of creating objects by ourself we can create enum

//        Status s = Status.Success; // We can only use the objects which are mentioned in the enum class
//        System.out.println(s);
//        System.out.println(s.ordinal());
//
//        Status ss[] = Status.values();
//        System.out.println(ss[0]);
//
//
//        for(Status st: ss){
//            System.out.println(st+":"+st.ordinal());
//        }

        Status s = Status.Pending ;
        System.out.println(s.getClass().getSuperclass()); // Enum in Java by default extends a Enum Class
        switch(s)
        {
            case Running:
                System.out.println("All Good");
                break;

            case Failed:
                System.out.println("Try Again");
                break;

            case Pending:
                System.out.println("Please Wait");
                break;

            default:
                System.out.println("Done");
                break;
        }
        if(s==Status.Running){
            System.out.println("All Good");
        }else if(s==Status.Failed){
            System.out.println("Try Again");
        }else if(s==Status.Success){
            System.out.println("Done");
        }else{
            System.out.println("Wait");
        }
    }
}

enum Status{
     // Here we will have different constants which we can use
     Running , Failed , Pending , Success // these are the responses from server end corresponding to the request send by the server
    // all of the above are objects of Status
    // different constants have different numbers it starts with 0 , 1, 2, 3 .....
}

// We can compare these constants with if and else , switch