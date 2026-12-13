import java.util.Scanner;

class Circle {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    double area() {
        return 3.1415926535 * radius * radius;
    }

    double circumference() {
        return 2 * 3.1415926535 * radius;
    }
}

public class task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            Circle c = new Circle(sc.nextDouble());
            System.out.printf("%.2f %.2f\n", c.area(), c.circumference());
        }
    }
}
