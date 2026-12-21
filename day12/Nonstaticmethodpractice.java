package day12;

public class Nonstaticmethodpractice {
    int subtract(int a,int b){
        return a-b;
    }
    String student(String name, String college, String city){
        return name+" "+college+" "+city;
    }
    public static void main(String[] args) {
        Nonstaticmethodpractice obj = new Nonstaticmethodpractice();
        System.out.println("The difference is: "+obj.subtract(20,10));
        System.out.println("The student details are: "+obj.student("Siddharth","Dr ngp it","Tiruppur"));

    }

    
}
