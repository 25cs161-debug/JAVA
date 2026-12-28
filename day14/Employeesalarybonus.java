package day14;

import java.util.Scanner;

class Employee {
    int id;
    String name;
    double basic;
    int experience;

    Employee(int id, String name, double basic, int experience) {
        this.id = id;
        this.name = name;
        this.basic = basic;
        this.experience = experience;
    }

    void calculate() {
        double hra = basic * 0.20;
        double da = basic * 0.10;
        double bonus = 0;

        if (experience >= 2 && experience <= 5) {
            bonus = basic * 0.05;
        } else if (experience > 5) {
            bonus = basic * 0.10;
        }

        double gross = basic + hra + da + bonus;
        double tax = 0;

        if (gross > 50000) {
            tax = gross * 0.05;
        }

        double net = gross - tax;

        System.out.println("HRA: " + (int) hra);
        System.out.println("DA: " + (int) da);
        System.out.println("Bonus: " + (int) bonus);
        System.out.println("Gross Salary: " + (int) gross);
        System.out.println("Tax: " + (int) tax);
        System.out.println("Net Salary: " + (int) net);
    }
}

public class Employeesalarybonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int id = sc.nextInt();
        String name = sc.next();
        double salary = sc.nextDouble();
        int exp = sc.nextInt();

        Employee e = new Employee(id, name, salary, exp);
        e.calculate();
        sc.close();
    }
}