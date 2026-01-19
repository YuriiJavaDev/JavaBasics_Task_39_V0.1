# Bank Loan Approval Logic (JavaBasics_Task_39_V0.1)

## 📖 Description
This project simulates a banking decision system using two distinct sets of evaluation rules. It focuses on **Complex Logical Expressions** and the strategic use of parentheses to enforce specific business requirements using the same applicant data.

The goal is to analyze how changing the grouping of logical AND (`&&`) and OR (`||`) operators affects the final credit approval result.

## 📋 Requirements Compliance
Task 39:
**Implement bank loan approval logic based on two different rule sets.**

**Requirements:**
- Initialize: `yourAge = 25`, `hasJob = true`, `hasCreditHistory = false`, `hasGuarantor = true`.
- **Rule 1**: Approved if (Age > 21 AND Job) OR (Credit History AND Guarantor).
- **Rule 2**: Approved if (Age > 21) AND (Job OR Credit History) AND (Guarantor).
- Output the results for both rules with descriptive labels.

## 🚀 Architectural Stack
- **Conditional Branching**: Advanced use of logical gates to represent corporate policies.
- **Priority Management**: Application of parentheses to override default operator precedence (AND before OR).
- **Clean Code Localization**: Codebase, comments, and documentation are strictly in English.

## 🏗️ Implementation Details
- **Logical Flow**: Each rule represents a different "strictness" level. Rule 1 allows access via two separate paths, while Rule 2 requires three distinct criteria to be met simultaneously.
- **Clean Code**: Adheres to naming conventions and utilizes professional descriptive output strings.
- **Documentation**: Includes class-level metadata for better maintainability.

## 🛠 Features
* **Decision Analysis**: Compares different logical structures side-by-side.
* **Business Logic Modeling**: Direct translation of human-readable rules into Java code.

## 📋 Expected result
```text
Loan approval status (Rule 1): true
Loan approval status (Rule 2): true
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Task_39_App.java # Main Entry Point & Loan Logic

Code
```java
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
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
