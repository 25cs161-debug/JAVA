package day14;

import java.util.Scanner;

class Time {
    int hours;
    int minutes;
    int seconds;

    Time(int hours, int minutes, int seconds) {
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
    }

    void add(Time t) {
        int totalSeconds = seconds + t.seconds;
        int totalMinutes = minutes + t.minutes;
        int totalHours = hours + t.hours;

        totalMinutes += totalSeconds / 60;
        totalSeconds %= 60;

        totalHours += totalMinutes / 60;
        totalMinutes %= 60;

        System.out.println(totalHours + " Hours "
                + totalMinutes + " Minutes "
                + totalSeconds + " Seconds");
    }
}

public class Timeaddition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Time t1 = new Time(sc.nextInt(), sc.nextInt(), sc.nextInt());
        Time t2 = new Time(sc.nextInt(), sc.nextInt(), sc.nextInt());

        t1.add(t2);
        sc.close();
    }
}
