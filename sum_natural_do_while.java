package Day3;

public class sum_natural_do_while {
    public static void main(String[] args){
        int i=1;
        int sum=0;
        do{
            sum += i;
            i++;
        }while(i<=5);
        System.out.println("The sum of natural numbers from 1 to 5 is: " + sum);
    }
}
