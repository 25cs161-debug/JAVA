package day07;
import java.util.*;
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
       System.out.println(name); 
       //string also consider space as a character
       System.out.println(" ".isEmpty()); //space is also character so is returns false
       System.out.println(" ".isBlank()); //blank does not consider spcae only string characters
       String s = "Hello";
       System.out.println(s.charAt(0)); //take each character
       String s2 = "Ab1";
       System.out.println(s2.codePointAt(0)); //codePoint returns unicode value
       System.out.println(s.indexOf('H')); //returns the index of the character String in group of string
       String newname = " Hello Java World ";
       System.out.println(newname.indexOf("Java"));
       System.out.println(newname.indexOf('o',5)); // 5 is the starting index to check from that
       System.out.println(newname.lastIndexOf('o')); //returns the index where o is at last
       System.out.println(newname.lastIndexOf(1)); //returns -1;
       System.out.println(newname.contains("J"));  //returns true or false
       System.out.println(newname.startsWith("Hello"));   //returns true or false
       System.out.println(newname.endsWith("World"));    //returns true or false
       String a = "Apple";
       String b = "apple";
       System.out.println(a.equals(b)); //returns true or false
       //substring is used to extract certain characters form the string
       System.out.println(newname.substring(6)); //from 6 to entire string
       System.out.println(newname.substring(6,10));
       System.out.println(a.equalsIgnoreCase(b)); //if both the string are same like apple but only difference 
       // is upper or lower case it ignores it and compares the value
       System.out.println(newname.trim()); //only removes leading and ending spaces not middle spaces in strings
       System.out.println(newname.length()); //returns the size of the string
       System.out.println(newname.strip());  //same as trim
       System.out.println(newname.stripLeading()); //removes leading spaces
       System.out.println(newname.stripTrailing()); //removes last space
       String repla = "Siddharth";
       System.out.println(repla.replace('d','o'));
       System.out.println(String.join("-","2026","siddharth")); // it joins the strings with the first given eg -
       //output 2026-siddharth
       System.out.println("ab".repeat(5));
       String abc = "siddharth,2025,drngpit";
       String[] newabc = abc.split(","); //it splits the string upto the given character and store in it array
       System.out.println(Arrays.toString(newabc));
       




    }
    
}
