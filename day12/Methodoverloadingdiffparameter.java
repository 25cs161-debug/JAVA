package day12;

public class Methodoverloadingdiffparameter {

    /*more than one method/function with same name but with different parameters so when calling one of the function
    if decides which methods by looking at the no of arguments or type of arguments passing to it*/
    static String display(String name,String email){
             return name+" "+email;
    }
    static String display(String name){ /*the parameter must differ from no of arguments or data type of arguments or 
                                        order of the parameter*/ 
        return name;
    }
    public static void main(String[] args) {
        System.out.print(display("siddharth","abc@gmail.com"));
        System.out.println();
        System.out.print(display("Siddharth"));
    }
    
}
