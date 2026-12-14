package day05;

public class Sumandaveragearray {
    public static void main(String[] args) {
        int[] a = {10,20,30,40,50};
        int sum = 0;
        double average = 0;
        for(int nums: a){
            sum+=nums;
        }
        average = (double)sum/a.length;
        System.out.println("Sum: "+sum);
        System.out.print("Average: "+average);
    }
    
}
