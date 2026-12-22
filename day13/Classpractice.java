package day13;

class Student{
    String name;
    int age;
    String department;
    void display(){
        System.out.println(name+" "+age+" "+department);
    }
}
class Employee{
    int empid;
    String name;
    float salary;
    void display(){
        System.out.println(empid+" "+name+" "+salary);
    }
}
class Car{
    String brand;
    String model;
    float price;
    void display(){
        System.out.println(brand+" "+model+" "+price);
    }
}
class Mobile{
    String brand;
    String ram;
    String storage;
    void display(){
        System.out.println(brand+" "+ram+" "+storage);
    }
}
class Book{
    String title;
    String author;
    float price;
    void display(){
        System.out.println(title+" "+author+" "+price);
    }
}
class BankAccount{
    int accnum;
    String name;
    float balance;
    void display(){
        System.out.println(accnum+" "+name+" "+balance);
    }
}
class Product{
    String product1;
    String product2;
    String product3;
    String product4;
    String product5;
    void display(){
        System.out.println(product1+" "+product2+" "+product3+" "+product4+" "+product5);
    }
}

public class Classpractice {
    public static void main(String[] args) {
        Student obj = new Student();
        Student obj2 = new Student();
        Student obj3 = new Student();
        obj.name= "siddharth";
        obj.age= 19;
        obj.department = "cse";
        obj2.name= "siddharth";
        obj2.age= 19;
        obj2.department = "cse";
        obj3.name= "siddharth";
        obj3.age= 19;
        obj3.department = "cse";
        obj.display();
        obj2.display();
        obj3.display();
        Employee ep = new Employee();
        ep.empid= 1234;
        ep.name = "kumar";
        ep.salary = 10000;
        ep.display();
        Car c = new Car();
        c.brand = "suzuki";
        c.model = "y10";
        c.price = 100000;
        c.display();
        Mobile m = new Mobile();
        m.brand = "Redmi";
        m.ram = "ddr5";
        m.storage = "1tb";
        m.display();
        Book b = new Book();
        b.title = "Harry potter";
        b.author = "JK rowling";
        b.price = 700;
        b.display();
        BankAccount ba = new BankAccount();
        ba.accnum= 1234;
        ba.name = "rajesh";
        ba.balance = 10000;
        ba.display();
        Product p = new Product();
        p.product1 = "Apple";
        p.product2= "Stapler";
        p.product3= "Paper";
        p.product4= "Pen";
        p.product5 = "Eraser";
        p.display();

        



    }
    
}
