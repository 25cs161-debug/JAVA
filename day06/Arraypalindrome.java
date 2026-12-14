package day06;

public class Arraypalindrome {
    public static void main(String[] args) {
        int[] a = {1,2,1,2,2};
        int start = 0;
        int end = a.length-1;
        boolean palindrome = true;
        while(start<=end){
            if(a[start]!=a[end]){
                palindrome = false;
                break;
            }
            start++;
            end--;
        }
        if(palindrome){
            System.out.print("The array is palindrome");
        }
        else{
            System.out.print("The array is not palindrome");
        }
    }
    
}
