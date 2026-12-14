public class Practicetypecasting {
    public static void main(String[] args) {
        //q1 store the marks 85 in an int. copy it into a double and print the double
        int marks = 85;
        double marks2 = marks;
        System.out.println(marks2);

        //q2 total of 3 subjects is 240 print average as decimal
        int total = 240;
        float average = (float) total/3;
        System.out.println(average);

        //q3 price is 99.99 store only whole rupees n an int and print it
        double price = 99.99;
        int rupees = (int) price;
        System.out.println(rupees);

        //q4 print the code of the letter a. then print the character that has the code 100
        char c = 'a';
        int num = (int) c;
        char find = (char) 100;
        System.out.println(num);
        System.out.println(find);

        //q5 print(double) (7/2) and (double) 7/2 
        double ans1 = (double) (7/2);
        double ans2= (double) 7/2;
        System.out.println(ans1);
        System.out.println(ans2);


    }
    
}
