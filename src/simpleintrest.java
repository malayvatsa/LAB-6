import java.util.Scanner;

class Bank {

    double balance;

    Bank(double balance) {
        this.balance = balance;
    }

    static class InterestCalculator {

        static double simpleInterest(double p, double r, double t) {
            return (p * r * t) / 100;
        }

        static void showBalance() {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter balance");
            double bal = sc.nextDouble();

            Bank b = new Bank(bal);
            System.out.println("Balance is " + b.balance);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter principal");
        double p = sc.nextDouble();

        System.out.println("Enter rate");
        double r = sc.nextDouble();

        System.out.println("Enter time");
        double t = sc.nextDouble();

        double si = InterestCalculator.simpleInterest(p, r, t);

        System.out.println("Simple Interest: " + si);

        InterestCalculator.showBalance();
    }
}