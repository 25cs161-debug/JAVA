package day10;

public class Printlastrow2darray {
    public static void main(String[] args) {
        int[][] arr = {{1,2}, 
                       {3,4},}; 
          int i=arr.length-1;              
        for(int j=0;j<arr[i].length;j++){
            System.out.print(arr[i][j]+" ");
        }
    }
    
}
