package day16.Inheritancepractice;

public class Multilevel5 {
    public static void main(String[] args) {
        Student31 obj = new Student31("Anna university", "Dr.N.G.P IT", "Siddharth.S", 19);
        obj.display();
    }
}
//Create University → College → Student. Display university name, college name, and student details.
class University{
    String name;
    University(String name){
        this.name = name;
    }
}
class College extends University{
    String name0;
    College(String name,String name0){
        super(name);
        this.name0 = name0;
    }
}
class Student31 extends College{
    String name1;
    int age;
    Student31(String name,String name0,String name1,int age){
        super(name, name0);
        this.name1 = name1;
        this.age=age;
    }
    void display(){
        System.out.println("University name: "+name );
        System.out.println("College name: "+name0);
        System.out.println("Student details: "+name1+" "+age);
    }
}
