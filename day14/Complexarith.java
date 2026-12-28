package day14;

import java.util.Scanner;

class ComplexNumber {
    int real;
    int imaginary;

    ComplexNumber(int real, int imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    void calculate(ComplexNumber c) {
        int ar = real + c.real;
        int ai = imaginary + c.imaginary;

        int sr = real - c.real;
        int si = imaginary - c.imaginary;

        int mr = real * c.real - imaginary * c.imaginary;
        int mi = real * c.imaginary + imaginary * c.real;

        System.out.println("Addition: " + ar
                + (ai >= 0 ? " + " : " - ") + Math.abs(ai) + "i");

        System.out.println("Subtraction: " + sr
                + (si >= 0 ? " + " : " - ") + Math.abs(si) + "i");

        System.out.println("Multiplication: " + mr
                + (mi >= 0 ? " + " : " - ") + Math.abs(mi) + "i");
    }
}

public class Complexarith {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ComplexNumber c1 = new ComplexNumber(sc.nextInt(), sc.nextInt());
        ComplexNumber c2 = new ComplexNumber(sc.nextInt(), sc.nextInt());

        c1.calculate(c2);
        sc.close();
    }
}