package day16.Inheritancepractice;

public class Single2 {
    public static void main(String[] args) {
        Manager m = new Manager("Siddharth",10000,"Finance");
        m.display();
    }
    
}
//Create an Employee class with name and salary. Create a Manager class that inherits Employee and displays department details.
class Employee{
    String name;
    float salary;
    Employee(String name, float salary){
        this.name = name;
        this.salary = salary;
    }
}
class Manager extends Employee{
    String dept;
    Manager(String name,float salary,String dept){
        super(name, salary);
        this.dept = dept;
    }
    void display(){
        System.out.println("Name: "+name);
        System.out.println("Salary: "+salary);
        System.out.println("Department: "+dept);
    }
}