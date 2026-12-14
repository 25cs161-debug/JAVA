package day06;

public class Printdiagonal {
    public static void main(String[] args) {
       	int[][] a = {{1,2,3},
		          {4,5,6},
		          {7,8,9}};
		 int d1 = 0;
		 int d2=0;
		 int size = a.length;
		 for(int i=0;i<size;i++){
		     d1+=a[i][i];
		     d2+=a[i][size-1-i];
		 }
		 System.out.println("The sum of main diagonal:"+d1);
		 System.out.print("The sum of other diagonal: "+d2);
             


    }
    
}