public class Practice2 {
    public static void main(String[] args) {

        //q1 program to print same variables but with different values
        int a = 10;
        System.out.println(a);
        a=25;
        System.out.println(a);
        a=40;
        System.out.println(a);

        //q2 copy one variable to another
        int x=50;
        int y=x;
        System.out.println("a = "+ x + " b = "+y);
        x=99;
        System.out.println("a = "+x + " b= "+y);

        //q3 declaring variables together

        int first=1,second=2,third=3; //note each must be same data type
        System.out.println("a= "+first+ " b= "+second+ " c= "+third);
    }
    
}
