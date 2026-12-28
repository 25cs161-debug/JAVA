package day14;

import java.util.Scanner;

class Student {
    int roll;
    String name;
    int m1, m2, m3;
    int total;
    double average;
    String grade;

    Student(int roll, String name, int m1, int m2, int m3) {
        this.roll = roll;
        this.name = name;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;

        total = m1 + m2 + m3;
        average = total / 3.0;

        if (m1 < 35 || m2 < 35 || m3 < 35) {
            grade = "F";
        } else if (average >= 90) {
            grade = "A";
        } else if (average >= 75) {
            grade = "B";
        } else if (average >= 60) {
            grade = "C";
        } else if (average >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }
    }

    void display() {
        System.out.println(name + " - Total: " + total + " - Grade: " + grade);
    }
}

public class Studentranking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student s1 = new Student(sc.nextInt(), sc.next(),
                sc.nextInt(), sc.nextInt(), sc.nextInt());

        Student s2 = new Student(sc.nextInt(), sc.next(),
                sc.nextInt(), sc.nextInt(), sc.nextInt());

        Student s3 = new Student(sc.nextInt(), sc.next(),
                sc.nextInt(), sc.nextInt(), sc.nextInt());

        s1.display();
        s2.display();
        s3.display();

        int max = -1;

        if (!s1.grade.equals("F")) max = Math.max(max, s1.total);
        if (!s2.grade.equals("F")) max = Math.max(max, s2.total);
        if (!s3.grade.equals("F")) max = Math.max(max, s3.total);

        System.out.print("Top Scorers:");

        if (s1.grade.equals("F") == false && s1.total == max) {
            System.out.print(" " + s1.name);
        }

        if (s2.grade.equals("F") == false && s2.total == max) {
            System.out.print(" " + s2.name);
        }

        if (s3.grade.equals("F") == false && s3.total == max) {
            System.out.print(" " + s3.name);
        }
        sc.close();
    }
}
