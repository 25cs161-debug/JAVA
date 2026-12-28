package day16;

public class Methodoverriding {
    public static void main(String[] args) {
        dog d = new dog();
        d.sound();
        ex e = new ex();
        System.out.println(e.add(10, 20));
        System.out.println(e.add(10, 20, 30));
    }
    
}
//overriding
class animal{
    void sound(){
        System.out.println("Sound");
    }
}
class dog extends animal{
     /*i.e if the chlild method is sounds and parent method is sound and if we create a obj for child and call sound 
     even thought it is parent class method it will execute to prevent that we use override*/
    @Override         
    void sound(){       
        System.out.println("Dog sound");
    }
}
//overloading
class ex{
    int add(int a,int b){
        return a+b;
    }
    double add(double a,double b,double c){
        return a+b+c;
    }
}
