package Day3;

public class while_even {
    public static void main(String[] args){
        int i = 2;
        int sum=0;
        while(i<=20){
            if (i%2==0) {
                sum += i;
            }                                                                                       
            i++;
        }    
        System.out.println("The sum of even numbers from 2 to 20 is: " + sum);
    }
}
