package basics;

public class Operators {

    public static void main(String[] args) {

//        TASK 1
        System.out.println("TASK #1");
        int a = 25;
        int b = 4;

        System.out.println("A + B= " + (a + b));
        System.out.println("A - B= " + (a - b));
        System.out.println("A x B= " + (a * b));
        System.out.println("A / B= " + (a / b));
        System.out.println("A / B= " + ((double) a / b));
        System.out.println("A % B= " + (a % b));
        System.out.println();

//        TASK 2
        System.out.println("TASK #2");
        int balance = 5000;
        System.out.println("Initial Balance = " + balance);
        balance += 1500;
        System.out.println("Deposit +1500");
        System.out.println("Balance = " + balance);
        balance -= 750;
        System.out.println("Withdraw -750");
        System.out.println("Balance = " + balance);
        balance -= 2000;
        System.out.println("Pay University Fees -2000");
        System.out.println("Balance = " + balance);
        balance += 500;
        System.out.println("Receive Payment +500");
        System.out.println("Balance = " + balance);
        System.out.println();

//        TASK 3
        System.out.println("TASK #3");
        int attendance = 85;
        boolean feesPaid = true;
        int marks = 65;
        boolean hasMedicalExemption = false;

        boolean minimumAttendance = attendance >= 80;
        boolean minimumMarks = marks >= 50;
        boolean canSitExam = minimumAttendance && feesPaid;
        boolean meetsAttendanceRequirement = minimumAttendance || hasMedicalExemption;
        boolean feesUnpaid = !feesPaid;

        System.out.println("Attendance is at least 80 = " + minimumAttendance);
        System.out.println("Marks are at least 50 = " + minimumMarks);
        System.out.println("Student can sit in Examination = " + canSitExam);
        System.out.println("Student meets the attendance requirement or has a medical exemption = " + meetsAttendanceRequirement);
        System.out.println("Fees are Unpaid = " + feesUnpaid);
        System.out.println();

//        TASK 4
        System.out.println("TASK #4");
        int stock = 10;
        System.out.println("Initial Stock = " + stock);
        stock++;
        System.out.println("Incremented Stock = " + stock);
        stock++;
        System.out.println("Incremented Stock = " + stock);
        stock--;
        System.out.println("Decremented Stock = " + stock);

    }
}
