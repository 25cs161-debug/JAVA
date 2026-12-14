package day02;

public class Forloop {
    public static void main(String[] args) {
        for(int i=1;i<=10;i++){
            if(i==6) {
                break; //terminates the loop once this condition is satisfied
            }
            System.out.print(i+" ");
        }
        System.out.print("Loop stopped");
    }
    
}
