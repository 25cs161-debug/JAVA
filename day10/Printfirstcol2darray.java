package day10;

public class Printfirstcol2darray {
    public static void main(String[] args) {
         int[][] arr = {{1,2,3}, 
                       {4,5,6}, 
                       {7,8,9}};
        int j=0;
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i][j]+" ");
        }
    }
}
