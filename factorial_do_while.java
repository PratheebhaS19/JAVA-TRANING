package Day3;

public class factorial_do_while {
    public static void main(String[] args){
        int i=1;
        int fact=1;
        do{
            fact *= i;
            i++;
        }while(i<=5);
        System.out.println("The factorial of 5 is: " + fact);
    }
    
}
