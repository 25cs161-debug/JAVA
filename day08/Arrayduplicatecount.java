package day08;
public class Arrayduplicatecount {
    public static void main(String[] args) {
        int[] arr = {1,2,3,1,2,5};
        int[] b = new int[arr.length];
        //to find duplicate element
       for(int i=0;i<arr.length;i++){
        int count = 0;
        for(int j=i+1;j<arr.length;j++){
            if(arr[i]==arr[j]){
                count++;
            }
        }
        if(count!=0){
            System.out.print(arr[i]+" ");
        }
        else{
             
        }
       }
       System.out.println();

    }
}

    
