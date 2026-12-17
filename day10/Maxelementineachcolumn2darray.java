package day10;

public class Maxelementineachcolumn2darray {
    public static void main(String[] args) {
         int[][] arr = {{1,2,3},
                        {4,5,6},
                        {7,8,9}} ;            
        
         for(int j=0;j<arr.length;j++){
            int max=0;
            for(int i=0;i<arr.length;i++){
                 if(arr[i][j]>max){
                    max=arr[i][j];
                 }
            }
            System.out.println("The maximum element in the "+(j+1)+" column is "+max);
         }
    
}
    
}
