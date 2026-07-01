public class Strings {
    public static void main(String[] args) {
        String name = "Nirmalya";
        String str = new String("alok");  // creating string object
        System.out.println(str);

        String a = "Hello" ;
        String b = "World";
        System.out.println(a+b);

  // we get two references but same object
        String s1 = "abc";
        String s2 = "abc";
        System.out.println(s1==s2);

        // In heap area which is present inside the JVM , spring constant pool is present

        StringBuffer sb = new StringBuffer("Navin");
         // buffer size - 16 bytes - capacity of 16 characters
//        System.out.println(sb.capacity());

        sb.append(" reddy") ;
        sb.insert(0,"Java");
        sb.setLength(30);
        sb.ensureCapacity(100);
        System.out.println(sb);

        // stringbuilder is not thread safe while string buffer is thread safe
    }

}
