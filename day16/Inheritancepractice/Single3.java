package day16.Inheritancepractice;

public class Single3 {
    public static void main(String[] args) {
        Student s = new Student("Siddharth", 19, 1234, 90);
        s.display();
    }
    
}
//Create a Person class with name and age. Create a Student class that adds roll number and marks.
class Person{
    String name;
    int age;
    Person(String name, int age){
        this.name = name;
        this.age = age;
    }
}
class Student extends Person{
    int rollnum;
    int marks;
    Student(String name, int age,int rollnum, int marks){
        super(name, age);
        this.rollnum= rollnum;
        this.marks= marks;
    }
    void display(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Rollnum: "+rollnum);
        System.out.println("Marks: "+marks);
    }
}