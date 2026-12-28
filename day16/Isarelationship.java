package day16;

public class Isarelationship {
    public static void main(String[] args) {
        Employee e = new Employee(); // e is created for parent so only parent class methods can be executed
        e.work();
        Developer d = new Developer(); // d is a derived class so creating object for child can be used to run parent class methods
        d.work();
        d.coding();
    }
    
    
}
class Employee{
    void work(){
        System.out.println("Employee is working");
    }
}
class Developer extends Employee{ //developer is a employee
    void coding(){
        System.out.println("Developer is coding");
    }
}
