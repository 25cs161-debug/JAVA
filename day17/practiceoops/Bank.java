package day17.practiceoops;

public class Bank {
    public static void main(String[] args) {
        sbi sb = new sbi();
        hdfc hd = new hdfc();
        icici ic = new icici();
        sb.calculateInterest();
        hd.calculateInterest();
        ic.calculateInterest();
    }
    
}
//Create a Bank class with calculateInterest(). Override it in SBI, HDFC and ICICI.
class bank1{
    void calculateInterest(){
        System.out.print("This is bank class method");
    }
}
class sbi extends bank1{
    @Override
    void calculateInterest(){
        System.out.println("This is sbi class method");
    }
}
class hdfc extends bank1{
    @Override
    void calculateInterest(){
        System.out.println("This is hdfc class method");
    }
}
class icici extends bank1{
    @Override
    void calculateInterest(){
        System.out.println("This is icici class method");
    }
}
