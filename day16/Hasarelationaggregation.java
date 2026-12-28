package day16;

public class Hasarelationaggregation {
    public static void main(String[] args) {
        Professor p = new Professor("Ram");
        Department d = new Department("cse", p); //aggregation when object is passed to another object
        d.display();
    }
    
}//this is weak methods because class is also independent to each other
class Professor{
    String name;
    Professor(String name){
        this.name = name;
    }
}
class Department{
    String deptName;
    Professor professor;
    Department(String deptName, Professor professor){
        this.deptName = deptName;
        this.professor = professor;
    }
    void display(){
        System.out.println("Department: "+deptName);
        System.out.println("professor: "+professor.name);
    }
}
