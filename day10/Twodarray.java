package day10;
import java.util.Scanner;
public class Twodarray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        //thhis 2d array is a square matrix all rows have equal no of columns
        int row = in.nextInt();
        int col = in.nextInt();
        int[][] arr = new int[row][col];
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                arr[i][j]=in.nextInt();
            }
        }
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        in.close();

    }
    
}
