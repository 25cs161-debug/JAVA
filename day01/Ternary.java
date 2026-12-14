public class Ternary {
    public static void main(String[] args) {
        int marks = 72,a=8,b=15;
        String r = (marks>=40) ? "Pass" : "Fail";
        int max = (a>b) ? a:b;
        System.out.println(r);
        System.out.println(max);
        System.out.println((marks>=40) ? "Pass" : "Fail"); // this ternary operator can be assigned to the variable or directly in the print statement
    }
    
}
