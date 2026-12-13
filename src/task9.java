import java.util.Scanner;

class Employee {
    String name;
    int salary;

    Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }
}

public class task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Employee[] emps = new Employee[n];
        int sum = 0;
        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int salary = sc.nextInt();
            emps[i] = new Employee(name, salary);
            sum = sum + salary;
        }
        double avg = sum * 1.0 / n;
        for (int i = 0; i < n; i++) {
            if (emps[i].salary > avg) {
                System.out.println(emps[i].name);
            }
        }
    }
}
