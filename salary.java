package Day9;
import java.util.Scanner;

public class salary {

    static class Employee {
        String name;
        double basicSalary;

        void getDetails(Scanner sc) {
            System.out.print("Enter name: ");
            name = sc.next();

            System.out.print("Enter salary: ");
            basicSalary = sc.nextDouble();
        }

        void display() {
            System.out.println("Name: " + name);
            System.out.println("Salary: " + basicSalary);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Employee e1 = new Employee();
        Employee e2 = new Employee();
        Employee e3 = new Employee();

        System.out.println("Employee 1:");
        e1.getDetails(sc);

        System.out.println("Employee 2:");
        e2.getDetails(sc);

        System.out.println("Employee 3:");
        e3.getDetails(sc);

        Employee highest = e1;

        if (e2.basicSalary > highest.basicSalary) {
            highest = e2;
        }

        if (e3.basicSalary > highest.basicSalary) {
            highest = e3;
        }

        System.out.println("\nHighest Salary Employee:");
        highest.display();

        sc.close();
    }
}
