package day16.Inheritancepractice;

public class Hierarchical2 {
    public static void main(String[] args) {
        Developer31 obj = new Developer31("Developes new webpage and software");
        Tester obj2 = new Tester("Tester tests the web page or software created by developer","Manual");
        Manager31 obj3 = new Manager31("Manager manges the entire office","10","HR");
        obj.display();
        obj2.display();
        obj3.display();
    }
    
}
//Create an Employee parent class and Developer, Tester, and Manager child classes. Each should display its job role.
class Employee31{
    String developerrole;
    String Testerrole;
    String Managerrole;
    Employee31(String developerrole){
        this.developerrole=developerrole;
    }
    Employee31(String Testerrole,String testtype){
        this.Testerrole=Testerrole;
    }
    Employee31(String Managerrole,String noofemployee,String department ){
        this.Managerrole=Managerrole;
    }
    
}
class Developer31 extends Employee31{
    Developer31(String developerrole){
        super(developerrole);
    }
    void display(){
        System.out.println("The role of developer is: "+developerrole);
    }

}
class Tester extends Employee31{
    Tester(String Testerrole,String testtype){
        super(Testerrole,testtype);
    }
    void display(){
        System.out.println("The role of tester is: "+Testerrole);
    }
}
class Manager31 extends Employee31{
    Manager31(String Managerrole,String noofemployee,String department){
        super(Managerrole,noofemployee,department);

    }
    void display(){
        System.out.println("The role of manager is: "+Managerrole);
    }
}
