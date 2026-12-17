package day10;

public class Printlastcol2darray {
    public static void main(String[] args) {
         int[][] arr = {{1,2}, 
                       {3,4},}; 
                       
        int j = arr.length-1;
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i][j]+" ");
        }
    }
    
}
