package day14;
import java.util.Scanner;
public class Mobiletradein {
    public static void main(String[] args) {
          Scanner in = new Scanner(System.in);  
        String brand = in.nextLine();
        float price = in.nextFloat();
        int age = in.nextInt();
        in.nextLine();
        String condition = in.nextLine();

        Mobile m = new Mobile(brand,price,age,condition);
        m.calculate();
        in.close();
    }
    
}
class Mobile{
  String brand;
  float price;
  int age;
  String condition;
  Mobile(String brand,float price,int age,String condition){
    this.brand=brand;
    this.price=price;
    this.age=age;
    this.condition=condition;
  }
  void calculate(){
    if(age==1){
        double resale;
        if(condition.equals("Damaged")){
             resale = (price*0.8)-(price*0.25);
        }
        else{
            resale = price*0.8;
        }
        System.out.println("Resale value: "+resale);
    }
    else if(age==2){
        double resale;
        if(condition.equals("Damaged")){
            resale = (price*0.6)-(price*0.25);
        }
        else{
          resale=price*0.6;
        }
        System.out.println("Resale value: "+resale);
    }
    else if(age==3){
        double resale;
        if(condition.equals("Damaged")){
            resale=(price*0.4)-(price*0.25);
        }
        else{
         resale = price*0.4;
        }
        System.out.println("Resale value: "+resale);
    }
    else if(age>3){
        double resale;
         if(condition.equals("Damaged")){
            resale = (price*0.2)-(price*0.25);
         }
         else{
            resale=price*0.2;
         }
        System.out.println("Resale value: "+resale);
    }
  }
}
