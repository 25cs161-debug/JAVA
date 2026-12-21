package day12;

public class Methodoverloadingpractice {

    static double area(double area){
        return area*area;
    }
    static double area(double length,double width){
        return 0.5*length*width;
    }
    static double area2(double radius){
        return 3.14*radius*radius;
    }
    static double area2(double breadth,double height){
        return 0.5*breadth*height;
    }
    static int maximum(int a,int b){
        int max=0;
        if(a>b){
            max=a;
        }
        else{
            max=b;
        }
        return max;
    }
    static int maximum(int a,int b,int c){
        int max=0;
        if(a>b && a>c){
            max = a;
        }
        else if(b>a && b>c){
            max=b;
        }
        else{
            max=c;
        }
        return max;
    }
    static double volume(double area){
        return area*area*area;
    }
    static double volume(double length,double breadth,double height){
        return length*breadth*height;
    }
    static String student(String name,String college,String city){
        return name+" "+college+" "+city;
    }
    static String student(String name,String college){
        return name+" "+college;
    }
    static double simpleinterest(double principal,double annualinterest,double timeinyears){
        return (principal*annualinterest*timeinyears)/100;
    }
    static int simpleinterest(int principal,int annualinterest,int timeinyears){
        return (principal*annualinterest*timeinyears)/100;
    }
    static String convertstring(int a){
         return String.valueOf(a);
    }
    static String convertstring(double a){
        return String.valueOf(a);
    }
    public static void main(String[] args) {
        System.out.println("The area of sqaure is: "+area(5));
        System.out.println("The area of rectangle is: "+area(10,20));
        System.out.println("The area of circle is: "+area2(10));
        System.out.println("The area of triangle is: "+area2(10,20));
        System.out.println("The maximum of two numbers is: "+maximum(10, 20));
        System.out.println("The maximum of three numbers is: "+maximum(10,20,30));
        System.out.println("The volume of cube is: "+volume(20));
        System.out.println("The volume of cuboid is: "+volume(10,20,30));
        System.out.println("The student details are: "+student("Siddharth","Dr ngp it","tiruppur"));
        System.out.println("The student details are: "+student("Siddharth","Dr ngp it"));
        System.out.println("The simple interest is: "+simpleinterest(100000.00, 13.54, 6.8));
        System.out.println("The simple interest is: "+simpleinterest(200000, 14, 7));
        System.out.println("The string value of integer is: "+convertstring(10));
        System.out.println("The string value of the decimal is: "+convertstring(20.00));
    }
}
