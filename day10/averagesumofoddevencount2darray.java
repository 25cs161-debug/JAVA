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
       int divsum=0;
       int count2=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                sum=sum+arr[i][j];
                count++;
            }
        }
        System.out.println("The sum of elements are "+sum);
        System.out.println("The total number of elements is "+count);
        System.out.println("The average of matrix elements is "+(double)(sum/count));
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
        System.out.println("The number of elements greater than 50 "+count2);
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                if(arr[i][j]%5==0){
                    divsum+=arr[i][j];
                }
            }
        }
        System.out.print("The sum of elements divisible by 5 "+divsum);
    }
}
