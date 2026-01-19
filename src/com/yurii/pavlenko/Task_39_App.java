package com.yurii.pavlenko;

/**
 * Task_39_App: Bank Loan Approval Logic.
 * Demonstrates how different logical grouping (parentheses) changes
 * the outcome of business rules using the same input data.
 */
public class Task_39_App {
    public static void main(String[] args) {
        // Applicant data
        int yourAge = 25;
        boolean hasJob = true;
        boolean hasCreditHistory = false;
        boolean hasGuarantor = true;

        // Rule 1: (Age > 21 AND Job) OR (Credit History AND Guarantor)
        // (25 > 21 && true) || (false && true) -> (true && true) || false -> true || false = true
        boolean ruleOneApproved = (yourAge > 21 && hasJob) || (hasCreditHistory && hasGuarantor);

        // Rule 2: (Age > 21) AND (Job OR Credit History) AND (Guarantor)
        // (25 > 21) && (true || false) && (true) -> true && true && true = true
        boolean ruleTwoApproved = (yourAge > 21) && (hasJob || hasCreditHistory) && hasGuarantor;

        // Informative Console Output
        System.out.println("Loan approval status (Rule 1): " + ruleOneApproved);
        System.out.println("Loan approval status (Rule 2): " + ruleTwoApproved);
    }
}