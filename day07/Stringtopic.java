package day07;

public class Stringtopic {
    public static void main(String[] args) {
        String a = "Java"; //both the objects are java the the java will be stored in same memory location (String constant pool) because we need to save memory
           
        String b = "Java"; 
        String c = new String("Java");//java value is knows as literal in string
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(a==b);
        System.out.println(a==c);
        System.out.println(a.equals(b)); //== can be used if both the string literal are stored in same memory location
        System.out.print(a.equals(c)); //for different memory location used .equals()
    }   //note this is for same literal for two string name this is not for every value
}
