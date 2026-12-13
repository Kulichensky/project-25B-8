import java.util.Scanner;

class Temperature {
    String city;
    int value;

    Temperature(String city, int value) {
        this.city = city;
        this.value = value;
    }
}

public class task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Temperature[] temps = new Temperature[n];
        for (int i = 0; i < n; i++) {
            String city = sc.next();
            int value = sc.nextInt();
            temps[i] = new Temperature(city, value);
        }
        int max = temps[0].value;
        for (int i = 1; i < n; i++) {
            if (temps[i].value > max) {
                max = temps[i].value;
            }
        }
        for (int i = 0; i < n; i++) {
            if (temps[i].value == max) {
                System.out.println(temps[i].city + " " + temps[i].value);
            }
        }
    }
}
