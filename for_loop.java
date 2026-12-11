package Day3;

public class for_loop {
    public static void main(String[] args){
        for(int i=1;i<=30;i++){
            if(i%5==0){
                continue;
            }
            System.out.println("The value of i is: " + i);
        }
    }
}
