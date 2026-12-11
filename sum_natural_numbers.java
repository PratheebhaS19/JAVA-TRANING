package Day3;

public class sum_natural_numbers {
    public static void main(String[] args) {
        int i=1;
        int sum=0;
        while(i<=5){
            sum += i;
            i++;
        }
        System.out.println("The sum of natural numbers from 1 to 5 is: " + sum);
    }
    
}
