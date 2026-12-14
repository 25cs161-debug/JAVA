public class Assignment {
    public static void main(String[] args) {
        int x = 10;
        System.out.println(x+=5);
        System.out.println(x-=3);
        System.out.println(x*=2);
        System.out.println(x/=4);
        System.out.println(x%=4);

        int a,b,c;
        a=b=c=7; //chain assignment
        System.out.println(a+" "+b+" "+c);
    }
    
}
