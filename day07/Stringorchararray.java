package day07;

public class Stringorchararray {
    public static void main(String[] args) {
        char[] name = {'s','i','d','d','h','a','r','t','h'};
          String fullname = new String(name); //string fullname = (String) name; does not work becuase string is immutable
          System.out.println(fullname);
          String parti = new String(name,0,3);
          System.out.print(parti);

    }
    
}
