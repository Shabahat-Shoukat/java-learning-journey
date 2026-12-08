package basics;

import java.util.Scanner;

public class UserInput {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

//        TASK #1:
        System.out.println("-:Student registration system:-");
        System.out.println();
        System.out.print("Enter Your FullName: ");
        String fullName = input.nextLine();

        System.out.print("Enter Your Age: ");
        int age = input.nextInt();

        System.out.print("Enter Your Student ID: ");
        long studentId = input.nextLong();

        System.out.print("Enter Your CGPA: ");
        double cgpa = input.nextDouble();

        System.out.print("Enter Your Grade: ");
        char grade = input.next().charAt(0);

        System.out.print("Are You Enrolled? : ");
        boolean isEnrolled = input.nextBoolean();

        input.nextLine();
        System.out.print("Enter Your University Name: ");
        String uniName = input.nextLine();

        System.out.println("-:Student registration system:-");
        System.out.println("Name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("StudentID: " + studentId);
        System.out.println("CGPA: " + cgpa);
        System.out.println("Grade: " + grade);
        System.out.println("Enrollment Status: " + isEnrolled);
        System.out.println("University Name: " + uniName);


//        TASK #2: 
        System.out.print("-: Interactive marks calculator :-");
        System.out.println();
        System.out.print("Enter Subject 1 Marks: ");
        int sub1 = input.nextInt();

        System.out.print("Enter Subject 2 Marks: ");
        int sub2 = input.nextInt();

        System.out.print("Enter Subject 3 Marks: ");
        int sub3 = input.nextInt();

        int total = sub1 + sub2 + sub3;
        System.out.println("Total Marks: " + total);

        int maxMarks = 300;
        System.out.println("Maximum Marks: " + maxMarks);

        double average = (double)total / 3;
        System.out.println("Average: " + average);

        double percentage = ((double) total / maxMarks) * 100;
        System.out.println("Percentage: " + percentage + "%");

        long roundedPercentage = Math.round(percentage);
        System.out.println("Rounded Percentage: " + roundedPercentage + "%");


//        TASK #3:
        System.out.println("-: Interactive examination eligibility system:-");
        System.out.println();

        System.out.print("Enter Your Attendance Percentage: ");
        double attendancePercentage = input.nextDouble();

        System.out.print("Enter Obtained Marks: ");
        int obtainedMarks = input.nextInt();

        System.out.print("Fees Paid? : ");
        boolean feesPaid = input.nextBoolean();

        System.out.print("Medical Exemption? : ");
        boolean hasMedicalExemption = input.nextBoolean();
        
        boolean meetsAttendance = attendancePercentage>=80;
        System.out.println("Attendance at Least 80% : "+meetsAttendance);
        
        boolean hasPassed= obtainedMarks >=50;
        System.out.println("Marks at Least 50: "+hasPassed);
        
        boolean canSitExam = meetsAttendance && feesPaid;
        System.out.println("Eligible For Exam: "+canSitExam);
        boolean attendanceOrExemption = meetsAttendance || hasMedicalExemption;
        System.out.println("Attendance or Exemption: "+attendanceOrExemption);
        boolean feesUnpaid = !feesPaid;
        System.out.println("Fees Unpaid: "+feesUnpaid);
        input.nextLine();

//        TASK #4:
        System.out.println();
        System.out.println("-: Shopping Bill Calculator :-");
        System.out.print("Enter Product Name: ");
        String productName = input.nextLine();

        System.out.print("Enter Unit Price: ");
        double unitPrice = input.nextDouble();

        System.out.print("Enter Quantity: ");
        int quantity = input.nextInt();

        System.out.print("Enter Discount Percentage: ");
        double discountPercentage = input.nextDouble();

        double subTotal = unitPrice * quantity;
        double discountPrice = subTotal * (discountPercentage / 100);
        double finalTotal = subTotal - discountPrice;

        System.out.println();

        System.out.println("--------SHOPPING BILL--------");
        System.out.println("Product: " + productName);
        System.out.println("Unit Price: RM " + unitPrice);
        System.out.println("Quanity: " + quantity);
        System.out.println("Subtotal: RM " + subTotal);
        System.out.println("Discount: RM " + discountPrice);
        System.out.println("Final Total: RM " + finalTotal);

        input.close();
    }
}
