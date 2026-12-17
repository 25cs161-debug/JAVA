package day10;

public class averagesumofoddevencount2darray {
    public static void main(String[] args) {
         int[][] arr = {{1,2,3},
                        {4,5,6},
                        {7,8,9}} ;     
        int count=0;
        int sum=0;
        int oddsum=0;
        int evensum=0;
        int count2=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                sum=sum+arr[i][j];
                count++;
            }
        }
        System.out.println("The sum of elements are "+sum);
        System.out.println("The total number of elements is "+count);
        System.out.println("The average of matrix elements is "+(sum/count));
         for(int i=0;i<arr.length;i++){
            
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]%2==0){
                    evensum+=arr[i][j];
                }
                else{
                    oddsum+=arr[i][j];
                }
            }
        }
        System.out.println("The sum of add elements "+oddsum);
        System.out.println("The sum of even elements "+evensum);
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]>50){
                    count2++;
                }
            }
        }
        System.out.print("The number of elements greater than 50 "+count2);
    }
}
