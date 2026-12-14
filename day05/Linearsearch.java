package day05;

public class Linearsearch {
    public static void main(String[] args) {
        int[] a = {10,20,30,40,50};
        int target = 30;
        int index=-1;
        for(int i=0;i<a.length;i++){
            if(a[i]==target){
                index=i;
                break;
            }
        }
        if(index==-1){
            System.out.print("The element is not found");
        }
        else{
            System.out.print("The element "+target+" is found at the index "+index);
        }
    }
    
}
