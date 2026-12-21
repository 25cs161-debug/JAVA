package day12;
public class Passinganarray {
    static void change(int arr[]){
        arr[0]=100;
    }
    static int[] modify(int arr[]){
        return new int[]{20,30,40};
    }
    public static void main(String[] args) {
        int[] arr = {10,20,30};
        change(arr);
        System.out.println(arr[0]); // the array is modified by the method
        int[] arr2 = {30,40,50};
        modify(arr2);
        System.out.print(arr2[0]);
    }   
}
