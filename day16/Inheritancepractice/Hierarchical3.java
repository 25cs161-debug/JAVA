package day16.Inheritancepractice;

public class Hierarchical3 {
    public static void main(String[] args) {
        UPIPayment u = new UPIPayment();
        CardPayment c = new CardPayment();
        CashPayment cp = new CashPayment();
        u.display();
        c.display();
        cp.display();
    }
    
}
//Create a Payment parent class and UPIPayment, CardPayment, and CashPayment child classes.
class Payment{
    void display(){
        System.out.println("This is Payment parent class");
    }
}
class UPIPayment extends Payment{
    void display(){
        super.display();
        System.out.println("This is UPIPayment child class");
    }
}
class CardPayment extends Payment{
    void display(){
        System.out.println("This is CardPayment child class");
    }
}
class CashPayment extends Payment{
    void display(){
        System.out.println("This is CashPayment child class");
    }
}