import java.util.Scanner;

public class income_tax {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your income (rs): ");
        double income = sc.nextDouble();
        double tax = 0;

        if (income < 10000) {
            tax = 0;
        } else if (income <= 30000) {
            tax = (income - 10000) * 0.10;
        } else if (income <= 50000) {
            tax = (20000 * 0.10) + (income - 30000) * 0.20;
        } else {
            tax = (20000 * 0.10) + (20000 * 0.20) + (income - 50000) * 0.30;
        }

        System.out.println("Income: rs" + income);
        System.out.println("Calculated Tax: rs" + tax);
    }
}
