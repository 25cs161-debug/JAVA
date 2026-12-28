package day16.Inheritancepractice;

public class Multilevel4 {
    public static void main(String[] args) {
        SavingsAccount21 sa = new SavingsAccount21("Siddharth", 19, 1234, 10000, 3, 5);
        sa.interest();
    }
    
}
//Create Account → BankAccount → SavingsAccount. Implement account details, balance operations, and interest calculation.
class Account21{
    String name;
    int age;
    int accno;
    Account21(String name,int age,int accno){
        this.name = name;
        this.age = age;
        this.accno = accno;
    }
}
class BankAccount21 extends Account21{
    int balance;
    BankAccount21(String name,int age,int accno,int balance){
        super(name, age, accno);
        this.balance = balance;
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
class SavingsAccount21 extends BankAccount21{
    int rate;
    int time;
    SavingsAccount21(String name,int age,int accno,int balance,int rate,int time){
        super(name,age,accno,balance);
        this.rate=rate;
        this.time=time;
    }
    void interest(){
        deposit(1000);
        withdraw(1000);
        int interest = balance*rate*time/100;
        System.out.println("The interest is: "+interest);
    }
}