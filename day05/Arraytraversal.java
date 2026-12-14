package day05;

public class Arraytraversal {
    public static void main(String[] args) {
        int[] a= {1,2,3,4,5,6,7,8,9,10};
        int even =0;
        int odd = 0;
        for(int nums: a){ //for each loop or enhanced for loop 
            if(nums%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        System.out.println("Number of even: "+even);
        System.out.print("Number of odd: "+odd);

    }
    
}
