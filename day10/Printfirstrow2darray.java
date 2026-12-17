package day10;

public class Printfirstrow2darray {
    public static void main(String[] args) {
        int[][] arr = {{1,2,3}, 
                       {4,5,6}, 
                       {7,8,9}};
        int i=0;
        for(int j=0;j<arr[i].length;j++){
            System.out.print(arr[i][j]+" ");
        }
    }
    
}
