import java.util.Scanner;
public class LoanCalculator{
    public static void main(String args[]){
        int age,years,months;
        double salary,emi,loanAmount,interestRate,simpleInterest,totalPayable;
        String name;
        boolean ageEligible,eligible,salaryEligible,emiEligible;
        Scanner sc=new Scanner(System.in);
        // Taking customer details
        System.out.print("Name: ");
        name = sc.nextLine();
        System.out.print("Age: ");
        age = sc.nextInt();
        System.out.print("Salary: ");
        salary = sc.nextDouble();
        System.out.print("Loan amount: ");
        loanAmount = sc.nextDouble();
        System.out.print("Rate: ");
        interestRate = sc.nextDouble();
        System.out.print("Years: ");
        years = sc.nextInt();
        // Calculations
        months = years * 12;
        simpleInterest = (loanAmount * interestRate * years) / 100;
        totalPayable = loanAmount + simpleInterest;
        emi = totalPayable / months;
        // Eligibility conditions
        ageEligible = age >= 21 && age <= 60;
        salaryEligible = salary >= 25000;
        emiEligible = emi <= (salary * 0.40);
        eligible = ageEligible && salaryEligible && emiEligible;
        // Display summary
        System.out.println("\n========= LOAN SUMMARY =========");

        System.out.println("Customer        : " + name);
        System.out.printf("Loan amount     : %.2f%n", loanAmount);
        System.out.printf("Interest        : %.2f%n", simpleInterest);
        System.out.printf("Total payable   : %.2f%n", totalPayable);
        System.out.printf("Monthly EMI     : %.2f%n", emi);

        System.out.println("Duration        : " + months + " months");

        // Ternary operator
        System.out.println("Eligibility     : " + (eligible ? "Eligible" : "Not Eligible"));
         // Bonus: Reasons for rejection
        if (!eligible) {
            System.out.println("Reason(s):");

            if (!ageEligible) {
                System.out.println("Age must be between 21 and 60.");
            }

            if (!salaryEligible) {
                System.out.println("Monthly salary must be at least 25000.");
            }

            if (!emiEligible) {
                System.out.println("EMI exceeds 40% of monthly salary.");
            }
        }

        System.out.println("================================");

        sc.close();    
    }
}