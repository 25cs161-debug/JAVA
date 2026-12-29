package day17;

public class Encapsulation {
    public static void main(String[] args) {
        abcd obj = new abcd();
        obj.set(10);
        System.out.println(obj.get());
        obj.def();
    }
    
}
/* Encapsulation is the process of wrapping data(variables)andmethods into a single unit(class) and restricting direct access
   to the data */
class abcd{
    private int abc; //we cannot able to access this variable so use getter and setter methods

    public int get(){ //getter method to get private value
        return abc;
    }
    public void set(int abc){ //setter method to pass values
         this.abc=abc;
    }
    private int abcde(){ 
        return abc;
    }
    public  void def(){
        int c = abcde();
       System.out.println(c);
    }


}