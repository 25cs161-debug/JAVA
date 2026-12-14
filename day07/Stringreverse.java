package day07;
import java.util.*;
public class Stringreverse {
    public static void main(String[] args) {
        //method 1 using charAt function
        String st = "Siddharth";
        String rev = "";
        for(int i=st.length()-1;i>=0;i--){
            rev=rev+st.charAt(i);
        }
        System.out.println(rev);

        //method 2 using string builder method
        System.out.println( new StringBuilder(st).reverse().toString());
        //method 3 using two pointer method
        char[] arr = st.toCharArray();
        int left = 0;
        int right = arr.length-1;
        while(left<right){
            char temp = arr[left];
            arr[left]=arr[right];   
            arr[right]=temp;        
            left++;                 
            right--;
        }
        System.out.println(new String(arr));
        


    }
    
}
