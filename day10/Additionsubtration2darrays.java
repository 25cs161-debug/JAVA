package day10;

public class Additionsubtration2darrays {
    public static void main(String[] args) {
        int[][] arr1 = {{1,2,3}, {4,5,6}, {7,8,9}};
        int[][] arr2 = {{10,11,12},{13,14,15},{16,17,18}};
        int[][] sum = new int[arr1.length][arr1[0].length];
        int[][] difference = new int[arr1.length][arr1[0].length];
        for(int i=0;i<arr1.length;i++){
            for(int j=0;j<arr1.length;j++){
                sum[i][j] = arr1[i][j]+arr2[i][j];
                difference[i][j]= arr1[i][j]-arr2[i][j];
            }
        }
        for(int i=0;i<sum.length;i++){
            for(int j=0;j<sum[i].length;j++){
                System.out.print(sum[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
        for(int i=0;i<difference.length;i++){
            for(int j=0;j<difference[i].length;j++){
                System.out.print(difference[i][j]+" ");
            }
            System.out.println();
        }
    }
    
}
