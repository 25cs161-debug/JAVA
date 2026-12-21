package day12;

public class Passbyvalue {
    static int change(int x){
        x=100;
        return x;
    }
    public static void main(String[] args) {
        int a = 10;
        change(a);
        System.out.println(a); //the value 10 is printed as such 
        System.out.print(change(a)); //the value 10 is passed and it is modified by the method
    }
    
}
