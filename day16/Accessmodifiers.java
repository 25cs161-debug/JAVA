package day16;

public class Accessmodifiers {
    public static void main(String[] args) {
        sample s = new sample();
        s.display();
        setget obj = new setget();
        obj.seta(20);
        int result = obj.geta();
        System.out.println(result);
    }
    
}
class sample{
    int a = 10;
    public int b = 15;
    private int c = 20;
    protected int d = 25;
    void display(){
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
    }
}

class setget{
    private int a;
    public int geta(){
        return a;
    }
    public void seta(int a){
        this.a = a;
    }

}
