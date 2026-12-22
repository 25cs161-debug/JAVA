package day13;
 //constructor name must be same as class name
    //it does not have a return type
    //constructor cannot be inherited to use in another class it belong to the class where it is defined
    //it is invoked during object creation
    //constructor can be overloaded
    //a constructor can have access modifiers

class nonparaconstructor{
    int a;
    double b;
    String c;
    nonparaconstructor(){ //non parameterised constructor
        a = 10;
        b=54.6;
        c="Siddharth";
    }
    void display(){
        System.out.println(a+" "+b+" "+c);
    }

}
class paraconstructor{ //parameterised constructor
    String name;
    int age;
    paraconstructor(String n,int a){
        name = n;
        age = a;
    }
    void display(){
        System.out.println(name+" "+age);
    }
}
class constructoroverloading{
    String name;
    int age;
    float salary;
    char letter;
    constructoroverloading(String n, int a){
        name = n;
        age = a;
        System.out.println(name);
        System.out.println(age);
    }
    constructoroverloading(String n, int a,float s,char l){
        name =n;
        age = a;
        salary = s;
        letter = l;
        System.out.println(name+" "+age+" "+salary+" "+letter);
    }
    void display(){

    }

}
public class Constructor {
       public static void main(String[] args) {
        nonparaconstructor s = new nonparaconstructor();
        s.display();
        paraconstructor p =  new paraconstructor("Siddharth", 10); //we can pass it on run time
        p.display();
        constructoroverloading co = new constructoroverloading("Siddharth", 10);
        constructoroverloading cs = new constructoroverloading("Siddharth", 10,10000.0f,'c');
        co.display();
        cs.display();
    }
}
