package day10;

public class Printoddandevenelem2darray {
    public static void main(String[] args) {
         int[][] arr= {{1,2,3},
                       {4,5,6},
                       {7,8,9}};
        System.out.print("Even elements ");
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]%2==0){
                    System.out.print(arr[i][j]+" ");
                }
            }
        }
        System.out.println();
         System.out.print("Odd elements ");
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]%2!=0){
                    System.out.print(arr[i][j]+" ");
                }
            }
        }

    }
    
}
