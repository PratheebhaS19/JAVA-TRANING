package Day2;


public class largest_smallest {
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 20;
       

        if (num1 > num2) {
            System.out.println(num1 + " is the largest number.");
            System.out.println(num2 + " is the smallest number.");
        } else if (num2 > num1) {
            System.out.println(num2 + " is the largest number.");
            System.out.println(num1 + " is the smallest number.");
        } else {
            System.out.println("Both numbers are equal.");
        }
    }
}