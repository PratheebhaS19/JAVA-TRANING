package Day2;
import java.util.Scanner;
public class electricity_bill_units {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter Units:");
        int units=sc.nextInt();
        double billAmount;
        if (units < 0) {
            System.out.println("Invalid input. Units cannot be negative.");
        } else if (units <= 100) {
            billAmount = units * 1.5;
            System.out.println("Electricity Bill Amount: " + billAmount);
        } else if (units <= 200) {
            billAmount = units * 2.5;
            System.out.println("Electricity Bill Amount: " + billAmount);
        } else if (units <= 300) {
            billAmount = units * 3.5;
            System.out.println("Electricity Bill Amount: " + billAmount);
        } else {
            billAmount = units * 5.0;
            System.out.println("Electricity Bill Amount: " + billAmount);
        }  
        sc.close();  
    }
    
}
