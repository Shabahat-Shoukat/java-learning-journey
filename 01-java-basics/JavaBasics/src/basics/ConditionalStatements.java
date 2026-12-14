package basics;

import java.util.Scanner;

public class ConditionalStatements {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
//        TASK # 1: Number Analyzer

        System.out.print("Enter a Number: ");
        int num = input.nextInt();

        if (num > 0) {
            System.out.println("Number is Positive");
        } else if (num == 0) {
            System.out.println("Number is Zero");
        } else {
            System.out.println("Number is Negative");
        }

        if (num % 2 == 0) {
            System.out.println("Number is Even");
        } else {
            System.out.println("Number is Odd");
        }
        
        
//        TASK # 2: Student Grading System

        System.out.print("Enter Your Marks: ");
        int marks = input.nextInt();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid Marks");
        } else if (marks >= 80) {
            System.out.println("Grade A");
        } else if (marks >= 70) {
            System.out.println("Grade B");
        } else if (marks >= 60) {
            System.out.println("Grade C");
        } else if (marks >= 50) {
            System.out.println("Grade D");
        } else {
            System.out.println("Grade F");
        }
        
        
//        TASK # 3: Examination Eligibility System

        System.out.print("Enter Attendance Percentage :");
        int attendance = input.nextInt();

        System.out.print("Fees Cleared? : ");
        boolean feeStatus = input.nextBoolean();

        System.out.print("Medical Exemption? :");
        boolean medicalStatus = input.nextBoolean();

        if (attendance >= 80 || medicalStatus) {
            if (feeStatus) {
                System.out.println("Eligible For Examination");
            } else {
                System.out.println("Please Pay Outstanding Fees");
            }
        } else {
            System.out.println("Insufficient Attendance");
        }
        input.nextLine();

        
//        TASK # 4: Shopping Discount Calculator

        System.out.print("Enter Product Name: ");
        String productName = input.nextLine();

        System.out.print("Enter Unit Price: ");
        double price = input.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = input.nextInt();

        System.out.println("Product Name: " + productName);
        double subTotal = price * quantity;
        System.out.println("Subtotal : RM " + subTotal);
        double discountPercentage;
        if (subTotal >= 500) {
            discountPercentage = 20;
        } else if (subTotal >= 300) {
            discountPercentage = 15;
        } else if (subTotal >= 100) {
            discountPercentage = 10;
        } else {
            discountPercentage = 0;
        }
        System.out.println("Discount Percentage : " + discountPercentage + "%");
        double discount = discountPercentage / 100 * subTotal;
        System.out.println("Discount Amount : RM " + discount);
        double finalTotal = subTotal - discount;
        System.out.println("Final Total : RM " + finalTotal);

        
//        TASK # 5 : Interactive Calculator Using Switch
        
        System.out.print("Enter First Number : ");
        double firstNum = input.nextDouble();

        System.out.print("Enter Second Number : ");
        double secondNum = input.nextDouble();

        System.out.println("Select an Operation : ");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Remainder");
        System.out.print("Operation Number : ");

        int operation = input.nextInt();

        double result = 0;

        switch (operation) {
            case 1:
                result = firstNum + secondNum;
                System.out.println("Answer : " + result);
                break;
            case 2:
                result = firstNum - secondNum;
                System.out.println("Answer : " + result);
                break;
            case 3:
                result = firstNum * secondNum;
                System.out.println("Answer : " + result);
                break;
            case 4:
                if (secondNum == 0) {
                    System.out.println("Error: Cannot divide by zero.");
                } else {
                    result = firstNum / secondNum;
                    System.out.println("Division : " + result);
                }
                break;
            case 5:
                if (secondNum == 0) {
                    System.out.println("Error: Cannot be zero.");
                } else {
                    result = firstNum % secondNum;
                    System.out.println("Remainder : " + result);
                }
                break;
            default:
                System.out.println("Invalid Menu Selection");
                break;
        }
        input.nextLine();

        
//          Task # 6 : Basic Login System
        
        String correctUsername = "admin";
        String correctPassword = "java123";

        System.out.print("Enter UserName : ");
        String username = input.nextLine();

        System.out.print("Enter Password : ");
        String password = input.nextLine();

        if (username.equals(correctUsername)) {
            if (password.equals(correctPassword)) {
                System.out.println("Login Successful");
            } else {
                System.out.println("Incorrect Password");
            }
        } else {
            System.out.println("User Not Found");
        }
        String loginStatus = (username.equals(correctUsername) && password.equals(correctPassword) ? "Authorized" : "Unauthorized");
        System.out.println(loginStatus);

        input.close();

    }
}