package day13;

 class STUDENT{    //uppercase

}
class student{ //lowercase

}
class studentDetail{ //camel case

}
class StudentDetail{ //pascal case

}

class Method{
    int a;
    double b;
    String c;
    void display(){
        System.out.println(a+" "+b+" "+c);
    }

}
class Reference{
    String name;
}
public class Class {
    public static void main(String[] args) {
        Method obj = new Method();
        obj.a=10;
        obj.b=56.7;
        obj.c="Siddharth"; 
        Method obj2 = new Method();
        obj2.a=20;
        obj2.b=67.77;
        obj2.c="Dr. NGP IT";
        obj.display();
        obj2.display();
        Reference obj3 = new Reference();
        obj3.name = "siddharth";
        Reference obj4 = obj3;
        obj4.name = "Rahul";
        System.out.println(obj3.name); //variables are changeable to the latest changes it only visible
        System.out.print(obj4.name);
    }
}