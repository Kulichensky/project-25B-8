import java.util.Scanner;

class Date {
    int day;
    int month;
    int year;

    Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    boolean isLeapYear(int y) {
        return (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
    }

    boolean isValidDate() {
        if (year < 1 || month < 1 || month > 12 || day < 1) {
            return false;
        }
        int[] daysInMonth = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (isLeapYear(year)) {
            daysInMonth[2] = 29;
        }
        return day <= daysInMonth[month];
    }

    void updateDate(int d, int m, int y) {
        Date temp = new Date(d, m, y);
        if (temp.isValidDate()) {
            this.day = d;
            this.month = m;
            this.year = y;
        } else {
            System.out.println("Invalid date");
        }
    }

    String getDayOfWeek() {
        int q = day;
        int m = month;
        int y = year;
        if (m < 3) {
            m = m + 12;
            y = y - 1;
        }
        int k = y % 100;
        int j = y / 100;
        int h = (q + (13 * (m + 1)) / 5 + k + k / 4 + j / 4 + 5 * j) % 7;
        String[] days = {"Saturday", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};
        return days[h];
    }

    int toDays() {
        int days = year * 365 + day;
        for (int i = 1; i < month; i++) {
            int[] daysInMonth = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
            days = days + daysInMonth[i];
        }
        // add leap days
        days = days + year / 4 - year / 100 + year / 400;
        if (month <= 2 && isLeapYear(year)) {
            days = days - 1;
        }
        return days;
    }

    int calculateDifference(Date other) {
        int d1 = this.toDays();
        int d2 = other.toDays();
        if (d1 > d2) {
            return d1 - d2;
        }
        return d2 - d1;
    }

    void printDate() {
        String[] months = {"", "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"};
        System.out.println(months[month] + " " + day + ", " + year);
    }

    int compareTo(Date other) {
        if (this.year != other.year) {
            return this.year - other.year;
        }
        if (this.month != other.month) {
            return this.month - other.month;
        }
        return this.day - other.day;
    }
}

public class task11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // demo
        Date d1 = new Date(1, 1, 2023);
        Date d2 = new Date(15, 6, 2024);

        if (d1.isValidDate()) {
            System.out.print("Valid: ");
            d1.printDate();
        }

        System.out.println("Day of week: " + d1.getDayOfWeek());
        System.out.println("Difference: " + d1.calculateDifference(d2) + " days");

        // sorting example
        Date[] dates = {
            new Date(5, 3, 2022),
            new Date(1, 1, 2020),
            new Date(10, 12, 2021)
        };

        // bubble sort
        for (int i = 0; i < dates.length - 1; i++) {
            for (int j = 0; j < dates.length - 1 - i; j++) {
                if (dates[j].compareTo(dates[j + 1]) > 0) {
                    Date temp = dates[j];
                    dates[j] = dates[j + 1];
                    dates[j + 1] = temp;
                }
            }
        }

        System.out.println("Sorted dates:");
        for (int i = 0; i < dates.length; i++) {
            dates[i].printDate();
        }
    }
}
