public class Pracariasi {
    public static void main(String[] args) {
        //q1 sum,difference,product,quotient;
        int a=20;
        int b=6;
        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a/b);

        //q2 divide 17 by 5 and print the quotient and the remainder
        int num1=17;
        int num2=5;
        System.out.println("Quotient: "+(num1/num2));
        System.out.println("Remainder: "+(num1%num2));

        //q3 convert 130 minutes into hours and minutes
        int minutes = 130;
        int hour = minutes/60;
        int minutes2 =minutes%60;
        System.out.print(hour+" hours and ");
        System.out.println(minutes2+" minutes");

        //q4 find the area and perimeter of a rectangle with length 8 and width 5
        int length =8;
        int width = 5;
        int area = length * width;
        int perimeter = 2*(length+width);
        System.out.println("Area and perimeter of rectangle");
        System.out.println("Area: "+area);
        System.out.println("Perimeter: "+perimeter);


    }
    
}
