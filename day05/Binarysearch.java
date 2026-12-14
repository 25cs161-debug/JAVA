package day05;

import java.util.Scanner;
public class Binarysearch {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int no = in.nextInt();
        int[] a = new int[no];
        for(int i=0;i<no;i++){
            a[i]=in.nextInt();
        }
        System.out.print("Enter the element to find in the array: ");
        int key = in.nextInt();
        int low =0;
        int high = a.length-1;
        int index=-1;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(a[mid]==key){
                index=mid;
                break;
            }
            else if(a[mid]<key){
                low = mid+1;
            }
            else{
                high = mid-1;
            }
            
        }
        if(index==-1){
            System.out.print("Element is not found");
        }
        else{
        System.out.printf("The element %d is found at the index %d",key,index);
        }
        in.close();

    }
    
}
