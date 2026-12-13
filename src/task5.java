import java.util.Scanner;

class BankAccount {
    int balance;

    BankAccount(int balance) {
        this.balance = balance;
    }

    void deposit(int amount) {
        balance = balance + amount;
    }

    void withdraw(int amount) {
        balance = balance - amount;
    }
}

public class task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount(sc.nextInt());
        while (sc.hasNext()) {
            String op = sc.next();
            int amount = sc.nextInt();
            if (op.equals("deposit")) {
                account.deposit(amount);
            } else if (op.equals("withdraw")) {
                account.withdraw(amount);
            }
        }
        System.out.println(account.balance);
    }
}
