import java.util.Locale;
import java.util.Scanner;

public class EMICalculator {

    public static double calculateEMI(double principal, double annualRate, int tenureMonths) {
        if (annualRate == 0) {
            return principal / tenureMonths;
        }
        double monthlyRate = annualRate / (12 * 100);
        double emi = principal * monthlyRate * Math.pow(1 + monthlyRate, tenureMonths)
                     / (Math.pow(1 + monthlyRate, tenureMonths) - 1);
        return emi;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("=== EMI Calculator ===");
        System.out.print("Enter Principal Amount (₹): ");
        double principal = scanner.nextDouble();

        System.out.print("Enter Annual Interest Rate (%): ");
        double annualRate = scanner.nextDouble();

        System.out.print("Enter Loan Tenure (months): ");
        int tenure = scanner.nextInt();

        if (principal <= 0 || annualRate < 0 || tenure <= 0) {
            System.out.println("Error: Please enter valid positive values.");
            scanner.close();
            return;
        }

        double emi = calculateEMI(principal, annualRate, tenure);
        double totalPayment = emi * tenure;
        double totalInterest = totalPayment - principal;

        System.out.println("\n--- Results ---");
        System.out.printf("Monthly EMI        : ₹ %.2f%n", emi);
        System.out.printf("Total Payment      : ₹ %.2f%n", totalPayment);
        System.out.printf("Total Interest     : ₹ %.2f%n", totalInterest);
        System.out.printf("Principal Amount   : ₹ %.2f%n", principal);

        System.out.println("\n--- Amortization Schedule ---");
        System.out.printf("%-8s %-15s %-15s %-15s %-15s%n",
                "Month", "EMI", "Principal", "Interest", "Balance");
        System.out.println("-".repeat(70));

        double balance = principal;
        double monthlyRate = annualRate / (12 * 100);

        for (int month = 1; month <= tenure; month++) {
            double interestPart = balance * monthlyRate;
            double principalPart = emi - interestPart;
            balance -= principalPart;
            if (balance < 0) balance = 0;

            System.out.printf("%-8d ₹%-14.2f ₹%-14.2f ₹%-14.2f ₹%-14.2f%n",
                    month, emi, principalPart, interestPart, balance);
        }

        scanner.close();
    }
}
