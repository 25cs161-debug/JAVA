package day07;

public class Stringfunctions {
    public static void main(String[] args) {
        String name = "Tamil";
        name.concat(" Nadu"); //not possible (cant mutable the same object)
        System.out.println(name);

       name = name.concat(" Nadu"); //possible(name is here different object so mutable possible)
       System.out.println(name);

       name= name.toUpperCase();
       System.out.println(name);

       name = name.toLowerCase();
       System.out.print(name);

    }
    
}
