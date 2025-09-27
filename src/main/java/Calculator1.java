import java.util.Scanner;

public class Calculator1 {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);

        System.out.print("Enter loan amount (53000): ");
        double principal = Double.parseDouble(myScanner.nextLine());

        System.out.print("Enter annual interest rate (7.625): ");
        double annualRate = Double.parseDouble(myScanner.nextLine()) / 100;

        System.out.print("Enter loan term in years (15): ");
        int years = Integer.parseInt(myScanner.nextLine());

        int n = years * 12;
        double i = annualRate / 12;

        double monthlyPayment = principal * (i * Math.pow(1+i, n)) / (Math.pow(1+i, n) - 1);
        double totalInterest = (monthlyPayment * n) - principal;

        System.out.printf("Monthly Payment: $%.2f%n", monthlyPayment);
        System.out.printf("Total Interest Paid: $%.2f%n", totalInterest);
    }
}
