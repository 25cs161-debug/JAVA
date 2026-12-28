package day16.Inheritancepractice;

public class Single4 {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount(100000, 3, 5);
        sa.interest();
        sa.deposit(1000);
    }
    
}
//	Create a BankAccount class with deposit and withdraw methods. Create a SavingsAccount class with an interest calculation method.
class BankAccount{
    int balance;
    BankAccount(int balance){
        this.balance=balance;
    }
    void deposit(int a){
                balance+=a; 
                System.out.println("The new balance is: "+balance);
    }
    void withdraw(int a){
              if(a<=balance){
                balance-=a;
                System.out.println("The new balance is: "+balance);
              }
    }
}
class SavingsAccount extends BankAccount{
    float rate;
    int time;
    SavingsAccount(int balance,float rate,int time){
        this.rate = rate;
        this.time = time;
        super(balance);
    }
    void interest(){
        float interest = (balance*rate*time)/100;
        System.out.println("The interest is: "+interest);
    }
}