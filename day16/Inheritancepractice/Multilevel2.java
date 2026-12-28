package day16.Inheritancepractice;

public class Multilevel2 {
    public static void main(String[] args) {
        Developer21 d = new Developer21("Siddharth", 1234, "Java");
        d.display();
    }
    
}
//Create Person → Employee → Developer. Store personal details, employee ID, and programming language.
class Person21{
    String name;
    Person21(String name){
        this.name = name;
    }
}
class Employee21 extends Person21{
    int id;
    Employee21(String name,int id){
        super(name);
        this.id=id;
    }
}
class Developer21 extends Employee21{
    String language;
    Developer21(String name,int id,String language){
        super(name, id);
        this.language = language;
    }
    void display(){
        System.out.println("Name: "+name);
        System.out.println("Id: "+id);
        System.out.println("Language: "+language);
    }
}