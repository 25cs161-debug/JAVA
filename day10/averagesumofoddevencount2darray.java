package day10;
public class averagesumofoddevencount2darray {
    // Online Java Compiler (Editor)
// Write and run Java online using this editor.


    public static void main(String[] args) {
        int [][] a= {{4,2,3},
                    {4,5,65},
                    {7,1,9}};
        int count =0;
        int i,j;
        int sum =0;
        int evensum =0;
        int oddsum=0;
        int d=a.length;
        for (i=0;i<d;i++){
            for (j=0;j<d;j++){
                if (a[i][j]>=50){
                    System.out.print(a[i][j]);
                    System.out.println();
                }
                if (a[i][j]%5==0){
                    System.out.print(a[i][j]+" ");
                }if (a[i][j]%2==0){
                    evensum+=a[i][j];
                }else 
                    oddsum+=a[i][j];
                sum= sum+a[i][j];
                count++;
            }
        }
        System.out.println();
        System.out.println(count);
        System.out.println(sum);
        System.out.println((double)(sum/count));
        System.out.println(evensum);
        System.out.println(oddsum);
    }
}
       
    
