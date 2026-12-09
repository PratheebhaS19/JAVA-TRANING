package Day2; 
public class nested_if {
    public static void main(String[] args) {
        int marks = 75;
        if (marks >= 60) {
            if (marks >= 70) {
                System.out.println("Grade: C");
            } else {
                System.out.println("Grade: D");
            }
        } else {
            System.out.println("Grade: F");
        }
    }
}
