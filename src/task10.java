import java.util.Scanner;

class Book {
    String title;
    String author;
    int year;

    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }
}

public class task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            String title = sc.next();
            String author = sc.next();
            int year = sc.nextInt();
            Book b = new Book(title, author, year);
            if (b.year > 2000) {
                System.out.println(b.title + " " + b.author + " " + b.year);
            }
        }
    }
}
