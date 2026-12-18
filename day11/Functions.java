package day11;

public class Functions {
    static void welcome(){  //static because we need to call this functions without creating an object
        System.out.println("Welcome to java");
    }
    static int add(int a,int b){
        return a+b;

    }
    
    public static void main(String[] args) {
        welcome();
        System.out.println(add(10,20)); // or int x = add(5,10) then we can print the variable x
        
    }
    
}
