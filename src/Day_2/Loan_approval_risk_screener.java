package Day_2;

import java.util.*;

public class Loan_approval_risk_screener {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter credit score, annual income, and debt ratio :");
        int creditScore = sc.nextInt();
        double annualIncome = sc.nextDouble();
        double debtRatio = sc.nextDouble();

        if (creditScore < 600) {
            System.out.println("Loan decision --> Rejected");
        } else if (creditScore >= 750 && debtRatio <= 40) {
            System.out.println("Loan decision --> Approved (Prime 9.0%)");
        } else if (creditScore >= 600 && creditScore <= 749
                && debtRatio <= 35 && annualIncome >= 400000) {
            System.out.println("Loan Decision: Approved (Standard 11.5%)");
        } else {
            System.out.println("Loan decision --> Manual Review");
        }
    }
}
