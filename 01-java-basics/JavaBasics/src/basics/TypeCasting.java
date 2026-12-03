package basics;

public class TypeCasting {

    public static void main(String[] args) {

        int num = 150;
        double val = num;

        System.out.println(num);
        System.out.println(val);

        double price = 87.95;
        int finalPrice = (int) price;
        System.out.println(price);
        System.out.println(finalPrice);

        int obtainedMarks = 437;
        int totalMarks = 500;
        double percentage = (double) obtainedMarks / totalMarks * 100;
        long roundedPercentage = Math.round(percentage);
        System.out.println("Obtained Marks: " + obtainedMarks);
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Rounded Percentage: " + roundedPercentage + "%");

    }
}
