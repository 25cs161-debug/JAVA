package day16;

public class Hasarelationshipasso {
    public static void main(String[] args) {
        teacher t = new teacher("Siddharth");
        student s = new student("kumar");
        t.teach(s);  //Association when a object of one class to passed to another class method
    }
    
} //this is weak methods because class is also independent to each other
class teacher{
    String name;
    teacher(String name){
        this.name = name;
    }
    void teach(student s){
        System.out.println(name+" teaches "+s.name);

    }
}
class student{
    String name;
    student(String name){
        this.name=name;
    }
}
