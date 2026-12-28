package day14;

import java.util.Scanner;

class MovieTicket {
    String movie;
    int price;
    int tickets;

    MovieTicket(String movie, int price, int tickets) {
        this.movie = movie;
        this.price = price;
        this.tickets = tickets;
    }

    void calculate() {
        double total = price * tickets;

        if (tickets >= 7) {
            total = total - total * 0.20;
        } else if (tickets >= 4) {
            total = total - total * 0.10;
        }

        System.out.println("Movie: " + movie);
        System.out.println("Total Amount: " + (int) total);
    }
}

public class Movieticketbooking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String movie = sc.next();
        int price = sc.nextInt();
        int tickets = sc.nextInt();

        MovieTicket m = new MovieTicket(movie, price, tickets);
        m.calculate();
        sc.close();
    }
}