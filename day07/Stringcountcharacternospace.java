package day07;
import java.util.*;
public class Stringcountcharacternospace {
    public static void main(String[] args) {
        //program to count the no of characters in a string dont cound spaces
        String name = " Hello Java  Programming";
        int count=0;
        for(int i=0;i<name.length();i++){
            if(name.charAt(i)!=' '){
                  count++;
            }
            }
            System.out.print(count);
        }
    }
    

