package day17.practiceoops;

public class Payment {
    public static void main(String[] args) {
        upi up = new upi();
        creditcard cr = new creditcard();
        cash ch = new cash();
        up.pay();
        cr.pay();
        ch.pay();
    }
    
}
//Create a Payment class with pay(). Override it in UPI, CreditCard and Cash.
class Payment2{
    void pay(){
      System.out.println("This is payment2 class pay method");
    }
}
class upi extends Payment2{
    @Override
    void pay(){
        System.out.println("This is upi class pay method");
    }
}
class creditcard extends Payment2{
    @Override
    void pay(){
        System.out.println("This is creditcard class pay method");
    }
}
class cash extends Payment2{
    @Override
    void pay(){
        System.out.println("This is cash class pay method");
    }
}